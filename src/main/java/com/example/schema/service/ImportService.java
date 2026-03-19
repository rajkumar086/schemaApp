package com.example.schema.service;

import com.example.schema.dto.BosRootDto;
import com.example.schema.dto.TransactionWrapperDto;
import com.example.schema.entity.FileImportLog;
import com.example.schema.entity.ReportDci;
import com.example.schema.entity.TransactionSummary;
import com.example.schema.mapper.ReportDciMapper;
import com.example.schema.mapper.TransactionMapper;
import com.example.schema.repository.FileImportLogRepository;
import com.example.schema.repository.ReportDciRepository;
import com.example.schema.repository.TransactionRepository;
import com.example.schema.utils.FileHashUtil;
import com.example.schema.utils.JsonSchemaValidatorUtil;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

@Service
public class ImportService {

    private final ObjectMapper mapper = new ObjectMapper();
    private final ReportDciRepository reportRepo;
    private final TransactionRepository txnRepo;
    private final FileImportLogRepository fileImportLogRepo;

    public ImportService(
            ReportDciRepository reportRepo, TransactionRepository txnRepo,FileImportLogRepository fileImportLogRepo) {

        this.fileImportLogRepo=fileImportLogRepo;
        this.reportRepo = reportRepo;
        this.txnRepo = txnRepo;
    }

    @Transactional
    public void importFile(File file) throws Exception {

        String hash = FileHashUtil.sha256(file);

        if (fileImportLogRepo.existsByFileHash(hash)) {
            throw new IllegalStateException(
                    "This file has already been imported"
            );
        }



        // 1️⃣ Validate
        JsonSchemaValidatorUtil.validate(file);

        // 2️⃣ Parse DTO
        BosRootDto root =
                mapper.readValue(file, BosRootDto.class);

        if (root.getLtt() == null) {
            throw new IllegalArgumentException(
                    "Only LTT format is supported currently"
            );
        }

        // 3️⃣ Map & save header
        ReportDci report =
                ReportDciMapper.toEntity(
                        root.getLtt().getReportDci());

        reportRepo.save(report);

        // Map transactions (BATCH)
        List<TransactionSummary> list = new ArrayList<>();

        for (TransactionWrapperDto w :
                root.getLtt().getSummaryList()) {

            list.add(
                    TransactionMapper.toEntity(
                            w.getTransaction(),
                            report
                    )
            );
        }

        txnRepo.saveAll(list);

        // record successful import
        fileImportLogRepo.save(
                new FileImportLog(hash, file.getName())
        );
    }
}

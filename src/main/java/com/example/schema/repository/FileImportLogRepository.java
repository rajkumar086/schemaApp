package com.example.schema.repository;

import com.example.schema.entity.FileImportLog;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FileImportLogRepository
        extends JpaRepository<FileImportLog, Long> {

    boolean existsByFileHash(String fileHash);
}

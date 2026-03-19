package com.example.schema.mapper;

import com.example.schema.dto.PaymentDto;
import com.example.schema.dto.PaymentWrapperDto;
import com.example.schema.dto.TransactionSummaryDto;
import com.example.schema.entity.Payment;
import com.example.schema.entity.ReportDci;
import com.example.schema.entity.TransactionSummary;

import java.util.ArrayList;
import java.util.List;

public class TransactionMapper {

    public static TransactionSummary toEntity(
            TransactionSummaryDto dto,
            ReportDci report) {

        TransactionSummary e = new TransactionSummary();
        e.setReport(report);

        e.setVcrr(dto.getVcrr());
        e.setTdnm(dto.getTdnm());
        e.setCdgt(dto.getCdgt());
        e.setTdoi(dto.getTdoi());

        e.setTtds(dto.getTtds());
        e.setTtax(dto.getTtax());
        e.setCamn(dto.getCamn());

        e.setFopi(dto.getFopi());
        e.setPrfr(dto.getPrfr());
        e.setRcpu(dto.getRcpu());

        e.setXlam(dto.getXlam());
        e.setCxla(dto.getCxla());

        e.setPacn(dto.getPacn());
        e.setPdnr(dto.getPdnr());

        e.setSysd(dto.getSysd());
        e.setTrnc(dto.getTrnc());
        e.setNrmt(dto.getNrmt());
        e.setPnme(dto.getPnme());
        e.setWcde(dto.getWcde());

        List<Payment> payments = new ArrayList<>();

        if (dto.getPayments() != null) {
            for (PaymentWrapperDto pw : dto.getPayments()) {
                PaymentDto pd = pw.getPayment();
                if (pd != null) {
                    Payment p = new Payment();
                    p.setTransaction(e);
                    p.setFopa(pd.getFopa());
                    p.setFopb(pd.getFopb());
                    payments.add(p);
                }
            }
        }

        e.setPayments(payments);
        return e;
    }
}


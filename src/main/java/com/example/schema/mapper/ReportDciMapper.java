package com.example.schema.mapper;

import com.example.schema.dto.ReportDciDto;
import com.example.schema.entity.ReportDci;

public class ReportDciMapper {

    public static ReportDci toEntity(ReportDciDto dto) {

        ReportDci e = new ReportDci();

        e.setSmid(dto.getSmid());
        e.setAncd(dto.getAncd());
        e.setRprd(dto.getRprd());
        e.setRqid(dto.getRqid());
        e.setBacn(dto.getBacn());
        e.setTdnm(dto.getTdnm());
        e.setCdgt(dto.getCdgt());
        e.setTdoi(dto.getTdoi());
        e.setBork(dto.getBork());
        e.setSiid(dto.getSiid());
        e.setFmrq(dto.getFmrq());
        e.setRevc(dto.getRevc());

        return e;
    }
}


package com.example.schema.entity;

import jakarta.persistence.*;
import lombok.Data;


@Entity
@Table(name = "report_dci")
@Data
public class ReportDci {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String smid;
    private String ancd;
    private String rprd;
    private String rqid;
    private String bacn;
    private String tdnm;
    private String cdgt;
    private String tdoi;
    private String bork;
    private String siid;
    private String fmrq;
    private String revc;
}

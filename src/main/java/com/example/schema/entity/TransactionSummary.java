package com.example.schema.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;


@Entity
@Table(name = "transaction_summary")
@Data
public class TransactionSummary {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "report_id")
    private ReportDci report;

    private String vcrr;
    private String tdnm;
    private String cdgt;
    private String tdoi;

    private BigDecimal ttds;
    private BigDecimal ttax;
    private BigDecimal camn;

    private String fopi;
    private String prfr;
    private String rcpu;

    private BigDecimal xlam;
    private BigDecimal cxla;

    private String pacn;
    private String pdnr;

    private String sysd;
    private String trnc;
    private String nrmt;
    private String pnme;
    private String wcde;

    @OneToMany(mappedBy = "transaction", cascade = CascadeType.ALL)
    private List<Payment> payments;
}

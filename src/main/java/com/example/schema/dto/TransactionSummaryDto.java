package com.example.schema.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
@Data
public class TransactionSummaryDto {

        @JsonProperty("VCRR") private String vcrr;
        @JsonProperty("TDNM") private String tdnm;
        @JsonProperty("CDGT") private String cdgt;
        @JsonProperty("TDOI") private String tdoi;

        @JsonProperty("SCDE") private String scde;
        @JsonProperty("SYEC") private String syec;
        @JsonProperty("SASP") private String sasp;
        @JsonProperty("PCJI") private String pcji;
        @JsonProperty("RDNR") private String rdnr;
        @JsonProperty("RCJI") private String rcji;
        @JsonProperty("MODD") private String modd;
        @JsonProperty("MODB") private String modb;


        @JsonProperty("BORK") private String bork;
        @JsonProperty("CCTJ") private String cctj;
        @JsonProperty("CUIN") private String cuin;

        @JsonProperty("TTDS") private BigDecimal ttds;
        @JsonProperty("TTAX") private BigDecimal ttax;
        @JsonProperty("CAMN") private BigDecimal camn;

        @JsonProperty("FOPI") private String fopi;
        @JsonProperty("PRFR") private String prfr;
        @JsonProperty("RCPU") private String rcpu;

        @JsonProperty("XLAM") private BigDecimal xlam;
        @JsonProperty("CXLA") private BigDecimal cxla;

        @JsonProperty("PACN") private String pacn;
        @JsonProperty("PDNR") private String pdnr;

        @JsonProperty("SYSD") private String sysd;
        @JsonProperty("TRNC") private String trnc;
        @JsonProperty("NRMT") private String nrmt;
        @JsonProperty("PNME") private String pnme;
        @JsonProperty("WCDE") private String wcde;

        @JsonProperty("Payments_List")
        private List<PaymentWrapperDto> payments;

}

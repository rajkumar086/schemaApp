package com.example.schema.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class ReportDciDto {
    @JsonProperty("SMID") private String smid;
    @JsonProperty("ANCD") private String ancd;
    @JsonProperty("RPRD") private String rprd;
    @JsonProperty("RQID") private String rqid;

    @JsonProperty("BACN") private String bacn;
    @JsonProperty("TDNM") private String tdnm;
    @JsonProperty("CDGT") private String cdgt;
    @JsonProperty("TDOI") private String tdoi;
    @JsonProperty("BORK") private String bork;
    @JsonProperty("SIID") private String siid;
    @JsonProperty("FMRQ") private String fmrq;
    @JsonProperty("REVC") private String revc;
}

package com.example.schema.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

@Data
public class LttDto {

    @JsonProperty("REPORT_DCI")
    private ReportDciDto reportDci;

    @JsonProperty("SUMMARY_LIST")
    private List<TransactionWrapperDto> summaryList;
}

package com.example.schema.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;


@Data
public class TransactionWrapperDto {
    @JsonProperty("TRANSACTION_SUMMARY")
    private TransactionSummaryDto transaction;
}

package com.example.schema.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;


@Data
public class PaymentWrapperDto {

    @JsonProperty("Payment")
    private PaymentDto payment;
}

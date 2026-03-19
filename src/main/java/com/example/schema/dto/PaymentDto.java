package com.example.schema.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.math.BigDecimal;


@Data
public class PaymentDto {

    @JsonProperty("FOPA") private String fopa;
    @JsonProperty("FOPB") private BigDecimal fopb;

}

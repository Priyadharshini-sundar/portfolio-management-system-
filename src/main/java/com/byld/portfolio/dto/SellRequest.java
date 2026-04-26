package com.byld.portfolio.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record SellRequest(
        @NotBlank String symbol,

        @NotNull
        @DecimalMin(value = "0.0001")
        BigDecimal quantity,

        @NotNull
        @DecimalMin(value = "0.0001")
        BigDecimal price
) {
}
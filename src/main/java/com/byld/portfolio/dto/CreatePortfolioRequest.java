package com.byld.portfolio.dto;

import jakarta.validation.constraints.NotBlank;

public record CreatePortfolioRequest(
        @NotBlank String clientName,
        @NotBlank String riskProfile
) {
}
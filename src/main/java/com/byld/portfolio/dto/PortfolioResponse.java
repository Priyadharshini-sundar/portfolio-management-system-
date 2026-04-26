package com.byld.portfolio.dto;

import java.math.BigDecimal;
import java.util.UUID;

public record PortfolioResponse(
        UUID id,
        String clientName,
        String riskProfile,
        BigDecimal cashBalance
) {
}
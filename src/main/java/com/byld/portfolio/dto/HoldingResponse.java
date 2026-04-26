package com.byld.portfolio.dto;

import java.math.BigDecimal;
import java.util.UUID;

public record HoldingResponse(
        UUID id,
        String symbol,
        BigDecimal quantity,
        BigDecimal avgCost
) {
}
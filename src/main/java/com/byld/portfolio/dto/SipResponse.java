package com.byld.portfolio.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public record SipResponse(
        UUID id,
        String symbol,
        BigDecimal amount,
        String cadence,
        LocalDate startDate,
        LocalDate nextRunDate,
        Boolean active
) {
}
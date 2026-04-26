package com.byld.portfolio.service;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class PriceService {

    public BigDecimal getCurrentPrice(String symbol) {
        return switch (symbol.toUpperCase()) {
            case "RELIANCE" -> new BigDecimal("2500.0000");
            case "INFY" -> new BigDecimal("1500.0000");
            case "TCS" -> new BigDecimal("3700.0000");
            default -> new BigDecimal("1000.0000");
        };
    }
}
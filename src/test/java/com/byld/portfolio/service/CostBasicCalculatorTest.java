package com.byld.portfolio.service;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.math.RoundingMode;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CostBasisCalculatorTest {

    @Test
    void shouldCalculateWeightedAverageCostAfterBuy() {
        BigDecimal oldQuantity = new BigDecimal("10");
        BigDecimal oldAvgCost = new BigDecimal("2500");

        BigDecimal buyQuantity = new BigDecimal("5");
        BigDecimal buyPrice = new BigDecimal("2800");

        BigDecimal oldValue = oldQuantity.multiply(oldAvgCost);
        BigDecimal newValue = buyQuantity.multiply(buyPrice);
        BigDecimal totalQuantity = oldQuantity.add(buyQuantity);

        BigDecimal newAvgCost = oldValue.add(newValue)
                .divide(totalQuantity, 4, RoundingMode.HALF_UP);

        assertEquals(new BigDecimal("2600.0000"), newAvgCost);
    }

    @Test
    void shouldCalculatePnlCorrectly() {
        BigDecimal quantity = new BigDecimal("10");
        BigDecimal avgCost = new BigDecimal("2500");
        BigDecimal sellPrice = new BigDecimal("2600");

        BigDecimal pnl = sellPrice.subtract(avgCost).multiply(quantity);

        assertEquals(new BigDecimal("1000"), pnl);
    }
}
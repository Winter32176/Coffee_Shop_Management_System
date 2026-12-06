package com.coffeeshop.discount;

import java.math.BigDecimal;

public class FixedDiscount implements DiscountStrategy {

    @Override
    public BigDecimal applyDiscount(BigDecimal total) {
        return total.subtract(new BigDecimal("2.00"))
                .max(BigDecimal.ZERO);
    }
}
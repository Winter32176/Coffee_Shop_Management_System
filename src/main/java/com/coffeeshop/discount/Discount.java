package com.coffeeshop.discount;

import java.math.BigDecimal;
import java.math.RoundingMode;

public abstract class Discount implements DiscountStrategy {

    private final BigDecimal discount;

    protected Discount(int percent) {
        if(percent>=0 && percent<=100){
        this.discount = BigDecimal.valueOf(percent)
                .movePointLeft(2);
    }else {
        throw new IllegalArgumentException("Bad input: " + percent);
        }
    }

    @Override
    public BigDecimal applyDiscount(BigDecimal total) {
        return total
                .multiply(BigDecimal.ONE.subtract(discount))
                .setScale(2, RoundingMode.HALF_UP);
    }
}
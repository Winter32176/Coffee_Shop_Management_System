package com.coffeeshop.coffee.cold;

import com.coffeeshop.coffee.Latte;

import java.math.BigDecimal;

public class ColdLatte implements Latte {
    @Override
    public String getName() {
        return "Super cold Latte";
    }

    @Override
    public BigDecimal getPrice() {
        return BigDecimal.valueOf(1.3);
    }

    @Override
    public double getWaterTemp(){
        return 23;
    }

    @Override
    public String getDescription() {
        return Latte.super.getDescription() + " > Cold";
    }

    @Override
    public String toString() {
        return getDescription();
    }
}
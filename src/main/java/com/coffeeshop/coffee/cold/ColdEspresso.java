package com.coffeeshop.coffee.cold;

import com.coffeeshop.coffee.Espresso;

import java.math.BigDecimal;

public class ColdEspresso implements Espresso {
    @Override
    public double getWaterTemp(){
        return 40;
    }

    @Override
    public String getName() {
        return "Cold Espresso";
    }

    @Override
    public BigDecimal getPrice() {
        return BigDecimal.valueOf(1.45);
    }

    @Override
    public String getDescription() {
        return Espresso.super.getDescription() + " > Cold";
    }

    @Override
    public String toString() {
        return getDescription();
    }
}
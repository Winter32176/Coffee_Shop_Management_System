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
        return "";
    }

    @Override
    public BigDecimal getPrice() {
        return null;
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
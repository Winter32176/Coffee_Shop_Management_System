package com.coffeeshop.coffee.hot;

import com.coffeeshop.coffee.Espresso;

import java.math.BigDecimal;

public class HotEspresso implements Espresso {
    private final EspressoAmount amount;

    public HotEspresso(EspressoAmount amount) {
        this.amount=amount;
    }

    @Override
    public String getName() {
        return "Hot Espresso";
    }

    @Override
    public BigDecimal getPrice() {
        return BigDecimal.ONE;
    }

    @Override
    public String getDescription() {
        return Espresso.super.getDescription()
                + " > Hot > "
                + amount.getDescription();
    }

    @Override
    public String toString() {
        return getDescription();
    }
}
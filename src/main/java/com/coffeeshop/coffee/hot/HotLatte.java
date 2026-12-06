package com.coffeeshop.coffee.hot;

import com.coffeeshop.coffee.Latte;

import java.math.BigDecimal;

public class HotLatte implements Latte {


    @Override
    public String getName() {
        return "Hot Latte";
    }

    @Override
    public BigDecimal getPrice() {
        return BigDecimal.TWO;
    }

    @Override
    public String getDescription() {
        return Latte.super.getDescription() + " > Hot";
    }

    @Override
    public String toString() {
        return getDescription();
    }
}
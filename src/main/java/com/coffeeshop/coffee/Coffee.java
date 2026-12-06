package com.coffeeshop.coffee;

import java.math.BigDecimal;

public interface Coffee {
    String getName();
    BigDecimal getPrice();

    default double getWaterTemp() {
        return 90;
    }

    default String getDescription() {
        return getName() + " | " + "with water temperature " + getWaterTemp() + " and price " + getPrice() + " EUR";
    }
}
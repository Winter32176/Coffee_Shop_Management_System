package com.coffeeshop.coffee.hot;

import java.util.Random;

public enum EspressoAmount{
    SINGLESHOT(1, "Single"),
    DOUBLESHOT(2, "Doppio");

    private final int amount;
    private final String description;

    EspressoAmount(int amount, String description) {
        this.amount = amount;
        this.description = description;
    }

    public int getAmount() {
        return amount;
    }

    public String getDescription() {
        return description;
    }

    public static EspressoAmount random(Random random) {
        var amounts = values();
        return amounts[random.nextInt(amounts.length)];
    }
}

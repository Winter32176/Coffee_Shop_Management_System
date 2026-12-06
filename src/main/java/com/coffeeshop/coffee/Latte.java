package com.coffeeshop.coffee;

public interface Latte extends Coffee {
    default double getMilkAmount() {
        return 200;
    }
    @Override
    default String getDescription() {
        return Coffee.super.getDescription() + "> with amount of milk " + getMilkAmount() + " > Latte";
    }
}
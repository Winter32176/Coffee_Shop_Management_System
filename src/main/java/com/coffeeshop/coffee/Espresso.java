package com.coffeeshop.coffee;

public interface Espresso extends Coffee {
    default double getPressure() {
        return 5;
    }
    @Override
    default String getDescription() {
        return Coffee.super.getDescription() + "> with pressure " + getPressure()+ "bar" + " > Espresso";
    }
}
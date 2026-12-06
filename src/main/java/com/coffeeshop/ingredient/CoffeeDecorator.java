package com.coffeeshop.ingredient;

import com.coffeeshop.coffee.Coffee;

import java.math.BigDecimal;

public abstract class CoffeeDecorator implements Coffee{
    protected final Coffee coffee;

    protected CoffeeDecorator(Coffee coffee) {
        this.coffee = coffee;
    }

    @Override
    public String getName() {
        return coffee.getName();
    }

    @Override
    public BigDecimal getPrice() {
        return coffee.getPrice();
    }

    @Override
    public double getWaterTemp() {
        return coffee.getWaterTemp();
    }

    @Override
    public String getDescription() {
        return coffee.getDescription();
    }

    @Override
    public String toString() {
        return getDescription();
    }
}
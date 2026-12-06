package com.coffeeshop.ingredient;

import com.coffeeshop.coffee.Coffee;

import java.math.BigDecimal;

public class MilkDecorator extends CoffeeDecorator {
    private final MilkType milkType;

    public MilkDecorator(Coffee coffee, MilkType milkType) {
        super(coffee);
        this.milkType = milkType;
    }


    @Override
    public BigDecimal getPrice() {
        return coffee.getPrice().add(milkType.getPrice());
    }

    @Override
    public String getDescription() {
        return coffee.getDescription()
                + " > " + milkType.getDescription();
    }
}
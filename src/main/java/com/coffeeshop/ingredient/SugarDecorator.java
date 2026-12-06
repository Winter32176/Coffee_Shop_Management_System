package com.coffeeshop.ingredient;
import com.coffeeshop.coffee.Coffee;

import java.math.BigDecimal;

public class SugarDecorator extends CoffeeDecorator {

    private final int amount;

    public SugarDecorator(Coffee coffee, int amount) {
        super(coffee);
        this.amount = amount;
    }

    @Override
    public BigDecimal getPrice() {
        return coffee.getPrice().add(
                new BigDecimal("0.10")
                        .multiply(BigDecimal.valueOf(amount))
        );
    }

    @Override
    public String getDescription() {
        return coffee.getDescription()
                + " > Sugar x" + amount;
    }
}
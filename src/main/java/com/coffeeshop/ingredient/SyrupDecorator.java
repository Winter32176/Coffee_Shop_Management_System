package com.coffeeshop.ingredient;
import com.coffeeshop.coffee.Coffee;

import java.math.BigDecimal;

public class SyrupDecorator extends CoffeeDecorator {

    private final int amount;

    public SyrupDecorator(Coffee coffee, int amount) {
        super(coffee);
        this.amount = amount;
    }

    @Override
    public BigDecimal getPrice() {
        return coffee.getPrice().add(
                new BigDecimal("0.15")
                        .multiply(BigDecimal.valueOf(amount))
        );
    }

    @Override
    public String getDescription() {
        return coffee.getDescription()
                + " > Syrup x" + amount;
    }
}
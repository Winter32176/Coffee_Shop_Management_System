package com.coffeeshop.coffee.factory;


import com.coffeeshop.coffee.Espresso;
import com.coffeeshop.coffee.Latte;
import com.coffeeshop.coffee.hot.EspressoAmount;
import com.coffeeshop.coffee.hot.HotEspresso;
import com.coffeeshop.coffee.hot.HotLatte;

import java.util.Random;

public  class HotCoffeeFactory implements CoffeeFactory {
    private final Random random = new Random(12345);

    @Override
    public Espresso createEspresso() {
        return new HotEspresso(EspressoAmount.random(random));
    }

    @Override
    public Latte createLatte() {
        return new HotLatte();
    }
}
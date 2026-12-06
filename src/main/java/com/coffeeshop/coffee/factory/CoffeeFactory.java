package com.coffeeshop.coffee.factory;

import com.coffeeshop.coffee.Espresso;
import com.coffeeshop.coffee.Latte;

public interface CoffeeFactory {
    Espresso createEspresso();
    Latte createLatte();
}
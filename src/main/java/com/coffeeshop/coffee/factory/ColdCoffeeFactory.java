package com.coffeeshop.coffee.factory;

import com.coffeeshop.coffee.Espresso;
import com.coffeeshop.coffee.Latte;
import com.coffeeshop.coffee.cold.ColdEspresso;
import com.coffeeshop.coffee.cold.ColdLatte;

public  class ColdCoffeeFactory implements CoffeeFactory {

    @Override
    public Espresso createEspresso() {
        return new ColdEspresso();
    }

    @Override
    public Latte createLatte() {
        return new ColdLatte();
    }
}
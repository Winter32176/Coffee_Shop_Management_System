package com.coffeeshop;

import com.coffeeshop.coffee.Coffee;
import com.coffeeshop.coffee.factory.CoffeeFactory;
import com.coffeeshop.coffee.factory.ColdCoffeeFactory;
import com.coffeeshop.coffee.factory.HotCoffeeFactory;

import java.util.Random;

class Main {
    public static void main() {

        Random random = new Random();

        CoffeeFactory factory = random.nextBoolean()
                ? new HotCoffeeFactory()
                : new ColdCoffeeFactory();

        Coffee espresso = factory.createEspresso();
        Coffee latte = factory.createLatte();
       // Coffee cappuccino = factory.createCappuccino();

        System.out.println(espresso.getDescription());
        System.out.println(latte.getDescription());
       // System.out.println(cappuccino.getDescription());
    }
}
package com.coffeeshop.order;

import com.coffeeshop.coffee.factory.CoffeeFactory;
import com.coffeeshop.order.factory.OrderFactory;

public class OrderService {

    public Order createOrder(
            OrderFactory orderFactory,
            CoffeeFactory coffeeFactory
    ) {
        Order order = orderFactory.createOrder();

        order.addItem(coffeeFactory.createEspresso());
        order.addItem(coffeeFactory.createLatte());

        return order;
    }
}
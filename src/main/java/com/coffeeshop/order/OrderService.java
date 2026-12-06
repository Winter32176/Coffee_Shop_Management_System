package com.coffeeshop.order;

import com.coffeeshop.coffee.factory.CoffeeFactory;
import com.coffeeshop.notification.OrderPublisher;
import com.coffeeshop.order.factory.OrderFactory;

public class OrderService {

    private final OrderPublisher publisher;

    public OrderService(OrderPublisher publisher) {
        this.publisher = publisher;
    }

    public Order createOrder(
            OrderFactory orderFactory,
            CoffeeFactory coffeeFactory
    ) {
        Order order = orderFactory.createOrder();

        order.addItem(coffeeFactory.createEspresso());
        order.addItem(coffeeFactory.createLatte());

        return order;
    }

    public void updateStatus(Order order, OrderStatus status) {

        if (order.getStatus() == status) {
            return;
        }

        order.setStatus(status);

        publisher.publish(order);
    }

}
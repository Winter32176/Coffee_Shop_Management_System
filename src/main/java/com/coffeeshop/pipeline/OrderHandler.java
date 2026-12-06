package com.coffeeshop.pipeline;

import com.coffeeshop.order.Order;

public abstract class OrderHandler {

    private OrderHandler next;

    public OrderHandler setNext(OrderHandler next) {
        this.next = next;
        return next;
    }

    public abstract void handle(Order order);

    protected void handleNext(Order order) {
        if (next != null) {
            next.handle(order);
        }
    }
}
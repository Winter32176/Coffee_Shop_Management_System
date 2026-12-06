package com.coffeeshop.pipeline;

import com.coffeeshop.notification.OrderPublisher;
import com.coffeeshop.order.Order;
import com.coffeeshop.order.OrderStatus;

import java.util.Random;

public class PaymentHandler extends OrderHandler {

    private final Random random;
    private final OrderPublisher publisher;

    public PaymentHandler(
            OrderPublisher publisher,
            Random random
    ) {
        this.publisher = publisher;
        this.random = random;
    }

    @Override
    public void handle(Order order) {

        System.out.println("[Payment] Processing payment...");

        boolean success = random.nextInt(100) < 90;

        if (!success) {
            order.setStatus(OrderStatus.CANCELLED);

            System.out.println("[Payment] Payment declined");

            return;
        }

        order.setStatus(OrderStatus.PAID);

        System.out.println("[Payment] Payment successful");

        publisher.publish(order);

        handleNext(order);
    }
}
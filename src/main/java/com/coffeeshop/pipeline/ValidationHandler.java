package com.coffeeshop.pipeline;

import com.coffeeshop.order.Order;
import com.coffeeshop.order.OrderStatus;

public class ValidationHandler extends OrderHandler {

    @Override
    public void handle(Order order) {

        System.out.println("[Validation] Checking order...");

        if (order.getStatus() != OrderStatus.CREATED) {
            System.out.println("[Validation] Invalid status");
            return;
        }

        if (order.getItems().isEmpty()) {
            cancel(order, "Order is empty");
            return;
        }

        boolean invalidPrice = order.getItems().stream()
                .anyMatch(coffee ->
                        coffee == null
                                || coffee.getPrice() == null
                                || coffee.getPrice().signum() < 0
                );

        if (invalidPrice) {
            cancel(order, "Invalid product price");
            return;
        }

        order.setStatus(OrderStatus.VALIDATED);

        System.out.println("[Validation] Success");

        handleNext(order);
    }

    private void cancel(Order order, String reason) {
        order.setStatus(OrderStatus.CANCELLED);
        System.out.println("[Validation] " + reason);
    }
}
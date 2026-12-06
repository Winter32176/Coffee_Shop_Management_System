package com.coffeeshop.notification;

import com.coffeeshop.order.Order;
import com.coffeeshop.order.OrderStatus;

public class KitchenObserver implements OrderObserver {

    @Override
    public void onOrderChanged(Order order) {

        if (order.getStatus() != OrderStatus.PAID) {
            return;
        }

        System.out.println(
                "[Kitchen] Preparing order: " + order.getId()
        );

        order.getItems().forEach(coffee ->
                System.out.println(
                        "[Kitchen] " + coffee.getDescription()
                )
        );
    }
}
package com.coffeeshop.notification;

import com.coffeeshop.order.Order;
import com.coffeeshop.order.OrderStatus;

public class AccountingObserver implements OrderObserver {

    @Override
    public void onOrderChanged(Order order) {

        if (order.getStatus() != OrderStatus.PAID) {
            return;
        }

        System.out.println(
                "[Accounting] Registered order: "
                        + order.getId()
        );

        System.out.println(
                "[Accounting] Revenue: "
                        + order.getFinalPrice() + " EUR"
        );
    }
}
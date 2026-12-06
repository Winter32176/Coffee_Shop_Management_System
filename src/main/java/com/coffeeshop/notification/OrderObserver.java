package com.coffeeshop.notification;

import com.coffeeshop.order.Order;

public interface OrderObserver {

    void onOrderChanged(Order order);
}
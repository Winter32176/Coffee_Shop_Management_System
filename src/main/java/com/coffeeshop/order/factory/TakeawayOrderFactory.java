package com.coffeeshop.order.factory;

import com.coffeeshop.order.Order;
import com.coffeeshop.order.TakeawayOrder;

public class TakeawayOrderFactory implements OrderFactory {

    private int nextPickupNumber = 1;

    public Order createOrder() {
        return new TakeawayOrder(nextPickupNumber++);
    }
}
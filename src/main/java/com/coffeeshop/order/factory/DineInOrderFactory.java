package com.coffeeshop.order.factory;

import com.coffeeshop.order.DineInOrder;
import com.coffeeshop.order.Order;

import java.util.Random;

public class DineInOrderFactory implements OrderFactory {

    private final Random random = new Random();

    public Order createOrder() {
        return new DineInOrder(
                random.nextInt(1, 21)
        );
    }
}
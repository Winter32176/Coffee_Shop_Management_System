package com.coffeeshop.order.history;

import com.coffeeshop.coffee.Coffee;

import java.util.List;
import java.util.UUID;

public record OrderMemento(
        UUID orderId,
        List<Coffee> items
) {
    public OrderMemento {
        items = List.copyOf(items);
    }
}
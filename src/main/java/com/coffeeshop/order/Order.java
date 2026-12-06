package com.coffeeshop.order;

import com.coffeeshop.coffee.Coffee;
import com.coffeeshop.order.history.OrderMemento;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public abstract class Order{
    private final UUID id = UUID.randomUUID();

    private final List<Coffee> items = new ArrayList<>();

    private OrderStatus status = OrderStatus.CREATED;

    private BigDecimal finalPrice;

    public UUID getId() {
        return id;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    public List<Coffee> getItems() {
        return List.copyOf(items);
    }


    public BigDecimal getFinalPrice() {
        return finalPrice;
    }

    public void setFinalPrice(BigDecimal finalPrice) {
        this.finalPrice = finalPrice;
    }

    public OrderMemento save() {
        ensureEditable();

        return new OrderMemento(id, items);
    }

    public void restore(OrderMemento memento) {
        ensureEditable();

        if (!id.equals(memento.orderId())) {
            throw new IllegalArgumentException(
                    "Memento belongs to another order"
            );
        }

        items.clear();
        items.addAll(memento.items());
    }

    private void ensureEditable() {
        if (status != OrderStatus.CREATED) {
            throw new IllegalStateException(
                    "Order cannot be modified: " + status
            );
        }
    }

    public void addItem(Coffee coffee) {
        ensureEditable();
        items.add(coffee);
    }

    public void removeItem(int index) {
        ensureEditable();
        items.remove(index);
    }

    public void replaceItem(int index, Coffee coffee) {
        ensureEditable();
        items.set(index, coffee);
    }
    public BigDecimal getTotalPrice() {
        return items.stream()
                .map(Coffee::getPrice)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public abstract String getOrderType();
}

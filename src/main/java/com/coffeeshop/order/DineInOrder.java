package com.coffeeshop.order;

public class DineInOrder extends Order {

    private final int tableNumber;

    public DineInOrder(int tableNumber) {
        this.tableNumber = tableNumber;
    }

    public int getTableNumber() {
        return tableNumber;
    }

    @Override
    public String getOrderType() {
        return "Dine-in";
    }
}
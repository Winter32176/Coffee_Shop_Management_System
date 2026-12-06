package com.coffeeshop.printer;

import com.coffeeshop.order.Order;

public class ModernPrinter implements ReceiptPrinter {

    @Override
    public void print(Order order) {
        System.out.println(
                "Modern printer: " + order.getId()
        );
    }
}
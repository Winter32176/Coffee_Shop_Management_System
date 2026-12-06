package com.coffeeshop.printer;

import com.coffeeshop.order.Order;

public interface ReceiptPrinter {

    void print(Order order);
}
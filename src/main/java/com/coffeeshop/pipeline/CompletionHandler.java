package com.coffeeshop.pipeline;

import com.coffeeshop.order.Order;
import com.coffeeshop.order.OrderStatus;
import com.coffeeshop.printer.ReceiptPrinter;

public class CompletionHandler extends OrderHandler {

    private final ReceiptPrinter printer;

    public CompletionHandler(ReceiptPrinter printer) {
        this.printer = printer;
    }

    @Override
    public void handle(Order order) {

        System.out.println("[Completion] Preparing order...");

        order.setStatus(OrderStatus.PREPARING);

        // Simulate coffee preparation
        System.out.println("[Completion] Coffee is ready");

        order.setStatus(OrderStatus.COMPLETED);

        printer.print(order);

        System.out.println("[Completion] Order completed");

        handleNext(order);
    }
}
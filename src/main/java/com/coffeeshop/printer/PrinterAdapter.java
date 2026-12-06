package com.coffeeshop.printer;

import com.coffeeshop.order.Order;
import com.coffeeshop.coffee.Coffee;

public class PrinterAdapter implements ReceiptPrinter {

    private final LegacyPrinter printer;

    public PrinterAdapter(LegacyPrinter printer) {
        this.printer = printer;
    }

    @Override
    public void print(Order order) {

        StringBuilder receipt = new StringBuilder();

        receipt.append("COFFEE SHOP\n");
        receipt.append("Order ID: ")
                .append(order.getId())
                .append("\n");

        receipt.append("Order type: ")
                .append(order.getOrderType())
                .append("\n");

        receipt.append("----------------------\n");

        for (Coffee coffee : order.getItems()) {

            receipt.append(coffee.getDescription())
                    .append(" | ")
                    .append(coffee.getPrice())
                    .append(" EUR\n");
        }

        receipt.append("----------------------\n");

        receipt.append("Subtotal: ")
                .append(order.getTotalPrice())
                .append(" EUR\n");

        receipt.append("Total: ")
                .append(order.getFinalPrice())
                .append(" EUR\n");

        printer.printText(receipt.toString());
    }
}
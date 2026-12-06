package com.coffeeshop.pipeline;

import com.coffeeshop.discount.DiscountStrategy;
import com.coffeeshop.order.Order;
import com.coffeeshop.order.OrderStatus;

import java.math.BigDecimal;

public class PricingHandler extends OrderHandler {

    private final DiscountStrategy strategy;

    public PricingHandler(DiscountStrategy strategy) {
        this.strategy = strategy;
    }

    @Override
    public void handle(Order order) {

        System.out.println("[Pricing] Calculating price...");

        BigDecimal subtotal = order.getTotalPrice();

        BigDecimal finalPrice = strategy.applyDiscount(subtotal);

        order.setFinalPrice(finalPrice);
        order.setStatus(OrderStatus.PRICED);

        System.out.println("[Pricing] Subtotal: " + subtotal);
        System.out.println("[Pricing] Final price: " + finalPrice);
        System.out.println("[Pricing] Strategy: "
                + strategy.getClass().getSimpleName());

        handleNext(order);
    }
}
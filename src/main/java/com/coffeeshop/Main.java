package com.coffeeshop;

import com.coffeeshop.coffee.Coffee;
import com.coffeeshop.coffee.factory.CoffeeFactory;
import com.coffeeshop.coffee.factory.ColdCoffeeFactory;
import com.coffeeshop.coffee.factory.HotCoffeeFactory;
import com.coffeeshop.ingredient.MilkDecorator;
import com.coffeeshop.ingredient.MilkType;
import com.coffeeshop.ingredient.SugarDecorator;
import com.coffeeshop.notification.AccountingObserver;
import com.coffeeshop.notification.KitchenObserver;
import com.coffeeshop.notification.OrderPublisher;
import com.coffeeshop.order.Order;
import com.coffeeshop.order.OrderService;
import com.coffeeshop.order.factory.DineInOrderFactory;
import com.coffeeshop.order.factory.OrderFactory;
import com.coffeeshop.order.factory.TakeawayOrderFactory;
import com.coffeeshop.order.history.OrderHistory;

import java.util.Random;

class Main {
    public static void main() {
        Random random = new Random();

        CoffeeFactory coffeeFactory = new HotCoffeeFactory();
        OrderFactory orderFactory = new DineInOrderFactory();

        Order order = orderFactory.createOrder();
        OrderHistory history = new OrderHistory(order);

        OrderPublisher publisher = new OrderPublisher();

        publisher.subscribe(new KitchenObserver());
        publisher.subscribe(new AccountingObserver());

        publisher.subscribe(order1 ->
                System.out.println(
                        "[Logger] Order " + order1.getId()
                                + " changed to " + order1.getStatus()
                )
        );
// Initial order
        order.addItem(coffeeFactory.createEspresso());

        printOrder(order);

// Add milk
        history.save();

        order.replaceItem(
                0,
                new MilkDecorator(
                        order.getItems().getFirst(),
                        MilkType.OAT
                )
        );

        printOrder(order);

// Add sugar
        history.save();

        order.replaceItem(
                0,
                new SugarDecorator(
                        order.getItems().getFirst(), 2
                )
        );

        printOrder(order);

// Undo
        System.out.println("=== UNDO 2x ===");

        history.undo();
        printOrder(order);

        history.undo();
        printOrder(order);

// Redo
        System.out.println("=== REDO 1x ===");

        history.redo();
        printOrder(order);
    }

    private static void printOrder(Order order) {

        System.out.println("=== ORDER ===");

        order.getItems().forEach(coffee ->
                System.out.println(coffee.getDescription())
        );

        System.out.println(
                "Total: " + order.getTotalPrice() + " EUR"
        );

        System.out.println();
    }
}
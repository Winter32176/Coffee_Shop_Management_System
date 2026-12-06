package com.coffeeshop;

import com.coffeeshop.coffee.*;
import com.coffeeshop.coffee.factory.*;
import com.coffeeshop.discount.*;
import com.coffeeshop.ingredient.*;
import com.coffeeshop.notification.*;
import com.coffeeshop.order.*;
import com.coffeeshop.order.factory.*;
import com.coffeeshop.order.history.*;
import com.coffeeshop.pipeline.*;
import com.coffeeshop.printer.*;

import java.util.List;
import java.util.Random;

public class Main {

    public static void main(String[] args) {

        Random random = new Random();

        // 1. Abstract Factory
        CoffeeFactory coffeeFactory = random.nextBoolean()
                ? new HotCoffeeFactory()
                : new ColdCoffeeFactory();

        // 2. Factory Method
        OrderFactory orderFactory = random.nextBoolean()
                ? new DineInOrderFactory()
                : new TakeawayOrderFactory();

        Order order = orderFactory.createOrder();

        order.addItem(coffeeFactory.createEspresso());
        order.addItem(coffeeFactory.createLatte());

        // 3. Memento
        OrderHistory history = new OrderHistory(order);

        history.save();

        // 4. Decorator
        Coffee coffee = order.getItems().get(0);

        coffee = new MilkDecorator(coffee, MilkType.OAT);
        coffee = new SugarDecorator(coffee, 2);

        order.replaceItem(0, coffee);

        // Simulate changing the order
        System.out.println("\n------------ Before change ------------");


        printListOfItems(order);

        System.out.println("\n----------------- Changing Order ----------------------");
        for (int i = 0; i < random.nextInt(5); i++) {
            if (random.nextBoolean()) {
                System.out.println("[History] Undo " + order.getItems().getLast());
                history.undo();

                if (random.nextBoolean()) {
                    System.out.println("[History] Redo " + order.getItems().getLast());
                    history.redo();
                }
            }
        }

        System.out.println("\n--------------- Change Complete ---------------");

        printListOfItems(order);

        System.out.println("\n----------------- ↑ Final Order ↑ --------------------\n");

        // 5. Strategy
        List<DiscountStrategy> strategies = List.of(
                new NoDiscount(),
                new LoyaltyDiscount(),
                new WeekendDiscount()
        );

        DiscountStrategy strategy = strategies.get(
                random.nextInt(strategies.size())
        );

        // 6. Observer
        OrderPublisher publisher = new OrderPublisher();

        publisher.subscribe(new KitchenObserver());
        publisher.subscribe(new AccountingObserver());

        // 7. Adapter
        ReceiptPrinter printer =
                new PrinterAdapter(new LegacyPrinter());

        // 8. Chain of Responsibility
        OrderHandler pipeline = new ValidationHandler()
                    .setNext(new PricingHandler(strategy))
                    .setNext(new PaymentHandler(publisher, random))
                    .setNext(new CompletionHandler(printer));

        // Execute pipeline
        pipeline.handle(order);

        System.out.println(
                "Final order status: " + order.getStatus()
        );
    }

    private static void printListOfItems(Order order) {
        for (var item: order.getItems()) {
            System.out.print(order.getItems().indexOf(item)+1 + ") ");
            System.out.println(item);
        }
    }
}
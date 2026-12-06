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
import java.util.function.UnaryOperator;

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
        // Espresso
        decorate(order, history, 0,
                coffee -> new MilkDecorator(coffee, MilkType.OAT));

        decorate(order, history, 0,
                coffee -> new SugarDecorator(coffee, 2));

        // Latte
        decorate(order, history, 1,
                coffee -> new MilkDecorator(coffee, MilkType.SOY));

        decorate(order, history, 1,
                coffee -> new SugarDecorator(coffee, 2));

        decorate(order, history, 1,
                coffee -> new SugarDecorator(coffee, 2));

        // Simulate changing the order
        System.out.println("\n------------ Before change ------------");


        printListOfItems(order);

        System.out.println("\n----------------- Changing Order ----------------------");
        int r=random.nextInt(1,5);
        for (int i = 0; i < r; i++) {
            if (random.nextBoolean()) {
                System.out.println("[History] Undo "); //+ order.getItems().getLast());
                history.undo();

                if (random.nextBoolean()) {
                    System.out.println("[History] Redo " );//+ order.getItems().getLast());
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
        OrderHandler pipeline = new ValidationHandler();

        pipeline
                .setNext(new PricingHandler(strategy))
                .setNext(new PaymentHandler(publisher, random))
                .setNext(new CompletionHandler(printer));

        pipeline.handle(order);

        System.out.println(
                "Final order status: " + order.getStatus()
        );
    }
    private static void decorate(
            Order order,
            OrderHistory history,
            int index,
            UnaryOperator<Coffee> decorator
    ) {
        Coffee current = order.getItems().get(index);
        Coffee updated = decorator.apply(current);

        history.save();

        order.replaceItem(index, updated);
    }

    private static void printListOfItems(Order order) {

        List<Coffee> items = order.getItems();

        for (int i = 0; i < items.size(); i++) {

            Coffee item = items.get(i);

            System.out.printf(
                    "%d) %s | Total: %.2f EUR%n",
                    i + 1,
                    item.getDescription(),
                    item.getPrice()
            );
        }
    }
}
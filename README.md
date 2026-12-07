## Application Execution Examples

The application generates orders automatically without requiring any user input. Coffee families, order types, discount strategies, order modifications, and payment outcomes demonstrate different application scenarios.

### Execution Summary

| Run   | Coffee Family | Order Type    | Discount      | Final Price | Status    |
| ----- | ------------- | ------------- | ------------- | ----------: | --------- |
| Run 1 | Hot           | Dine-in       | No discount   |       €4.60 | COMPLETED |
| Run 2 | Cold          | Takeaway      | No discount   |       €4.55 | COMPLETED |
| Run 3 | Hot           | Not displayed | Loyalty (15%) |       €4.08 | CANCELLED |

### Run 1 — Successful Hot Coffee Order

\<details> \<summary> View console output\</summary>

```text
> Task :com.coffeeshop.Main.main()

------------ Before change ------------
1) Hot Espresso | with water temperature 90.0 and price 1 EUR> with pressure 5.0bar > Espresso > Hot > Single > Oat milk > Sugar x2 | Total: 1.90 EUR
2) Hot Latte | with water temperature 90.0 and price 2 EUR> with amount of milk 200.0 > Latte > Hot > Soy milk > Sugar x2 > Sugar x2 | Total: 2.90 EUR

----------------- Changing Order ----------------------
[History] Undo
[History] Redo
[History] Undo
[History] Undo
[History] Redo

--------------- Change Complete ---------------
1) Hot Espresso | with water temperature 90.0 and price 1 EUR> with pressure 5.0bar > Espresso > Hot > Single > Oat milk > Sugar x2 | Total: 1.90 EUR
2) Hot Latte | with water temperature 90.0 and price 2 EUR> with amount of milk 200.0 > Latte > Hot > Soy milk > Sugar x2 | Total: 2.70 EUR

----------------- Final Order --------------------

[Validation] Checking order...
[Validation] Success
[Pricing] Calculating price...
[Pricing] Subtotal: 4.60
[Pricing] Final price: 4.60
[Pricing] Strategy: NoDiscount
[Payment] Processing payment...
[Payment] Payment successful
[Kitchen] Preparing order: f7f6b72a-9231-451c-bbc8-27ceb9f2825f
[Kitchen] Hot Espresso | with water temperature 90.0 and price 1 EUR> with pressure 5.0bar > Espresso > Hot > Single > Oat milk > Sugar x2
[Kitchen] Hot Latte | with water temperature 90.0 and price 2 EUR> with amount of milk 200.0 > Latte > Hot > Soy milk > Sugar x2
[Accounting] Registered order: f7f6b72a-9231-451c-bbc8-27ceb9f2825f
[Accounting] Revenue: 4.60 EUR
[Completion] Preparing order...
[Completion] Coffee is ready

=== LEGACY PRINTER ===
COFFEE SHOP
Order ID: f7f6b72a-9231-451c-bbc8-27ceb9f2825f
Order type: Dine-in
----------------------
Hot Espresso | with water temperature 90.0 and price 1 EUR> with pressure 5.0bar > Espresso > Hot > Single > Oat milk > Sugar x2 | 1.90 EUR
Hot Latte | with water temperature 90.0 and price 2 EUR> with amount of milk 200.0 > Latte > Hot > Soy milk > Sugar x2 | 2.70 EUR
----------------------
Subtotal: 4.60 EUR
Total: 4.60 EUR

======================
[Completion] Order completed
Final order status: COMPLETED

BUILD SUCCESSFUL in 473ms
```

\</details>

### Run 2 — Successful Cold Coffee Order

\<details> \<summary>View console output\</summary>

```text
> Task :com.coffeeshop.Main.main()

------------ Before change ------------
1) Cold Espresso | with water temperature 40.0 and price 1.45 EUR> with pressure 5.0bar > Espresso > Cold > Oat milk > Sugar x2 | Total: 2.35 EUR
2) Super cold Latte | with water temperature 23.0 and price 1.3 EUR> with amount of milk 200.0 > Latte > Cold > Soy milk > Sugar x2 > Sugar x2 | Total: 2.20 EUR

----------------- Changing Order ----------------------
[History] Undo
[History] Redo

--------------- Change Complete ---------------
1) Cold Espresso | with water temperature 40.0 and price 1.45 EUR> with pressure 5.0bar > Espresso > Cold > Oat milk > Sugar x2 | Total: 2.35 EUR
2) Super cold Latte | with water temperature 23.0 and price 1.3 EUR> with amount of milk 200.0 > Latte > Cold > Soy milk > Sugar x2 > Sugar x2 | Total: 2.20 EUR

----------------- Final Order --------------------

[Validation] Checking order...
[Validation] Success
[Pricing] Calculating price...
[Pricing] Subtotal: 4.55
[Pricing] Final price: 4.55
[Pricing] Strategy: NoDiscount
[Payment] Processing payment...
[Payment] Payment successful
[Kitchen] Preparing order: 1e05d08e-06a6-43c6-abce-063217b2a953
[Kitchen] Cold Espresso | with water temperature 40.0 and price 1.45 EUR> with pressure 5.0bar > Espresso > Cold > Oat milk > Sugar x2
[Kitchen] Super cold Latte | with water temperature 23.0 and price 1.3 EUR> with amount of milk 200.0 > Latte > Cold > Soy milk > Sugar x2 > Sugar x2
[Accounting] Registered order: 1e05d08e-06a6-43c6-abce-063217b2a953
[Accounting] Revenue: 4.55 EUR
[Completion] Preparing order...
[Completion] Coffee is ready

=== LEGACY PRINTER ===
COFFEE SHOP
Order ID: 1e05d08e-06a6-43c6-abce-063217b2a953
Order type: Takeaway
----------------------
Cold Espresso | with water temperature 40.0 and price 1.45 EUR> with pressure 5.0bar > Espresso > Cold > Oat milk > Sugar x2 | 2.35 EUR
Super cold Latte | with water temperature 23.0 and price 1.3 EUR> with amount of milk 200.0 > Latte > Cold > Soy milk > Sugar x2 > Sugar x2 | 2.20 EUR
----------------------
Subtotal: 4.55 EUR
Total: 4.55 EUR

======================
[Completion] Order completed
Final order status: COMPLETED

BUILD SUCCESSFUL in 458ms
```

\</details>

### Run 3 — Declined Payment with Loyalty Discount

\<details> \<summary>View console output\</summary>

```text
> Task :com.coffeeshop.Main.main()

------------ Before change ------------
1) Hot Espresso | with water temperature 90.0 and price 1 EUR> with pressure 5.0bar > Espresso > Hot > Single > Oat milk > Sugar x2 | Total: 1.90 EUR
2) Hot Latte | with water temperature 90.0 and price 2 EUR> with amount of milk 200.0 > Latte > Hot > Soy milk > Sugar x2 > Sugar x2 | Total: 2.90 EUR

----------------- Changing Order ----------------------

--------------- Change Complete ---------------
1) Hot Espresso | with water temperature 90.0 and price 1 EUR> with pressure 5.0bar > Espresso > Hot > Single > Oat milk > Sugar x2 | Total: 1.90 EUR
2) Hot Latte | with water temperature 90.0 and price 2 EUR> with amount of milk 200.0 > Latte > Hot > Soy milk > Sugar x2 > Sugar x2 | Total: 2.90 EUR

----------------- Final Order --------------------

[Validation] Checking order...
[Validation] Success
[Pricing] Calculating price...
[Pricing] Subtotal: 4.80
[Pricing] Final price: 4.08
[Pricing] Strategy: LoyaltyDiscount
[Payment] Processing payment...
[Payment] Payment declined
Final order status: CANCELLED

BUILD SUCCESSFUL in 483ms
```

\</details>

### Demonstrated Design Patterns

| Design Pattern          | Category   | Demonstrated Functionality                        |
| ----------------------- | ---------- | ------------------------------------------------- |
| Abstract Factory        | Creational | Creation of hot and cold coffee families          |
| Factory Method          | Creational | Creation of dine-in and takeaway orders           |
| Decorator               | Structural | Addition of milk and sugar to beverages           |
| Adapter                 | Structural | Integration with a legacy receipt printer         |
| Memento                 | Behavioral | Order modification through Undo and Redo          |
| Strategy                | Behavioral | Selection of different discount algorithms        |
| Observer                | Behavioral | Kitchen and accounting notifications              |
| Chain of Responsibility | Behavioral | Sequential order processing and early termination |

> **Note:** Application results may vary between executions because several operations are randomized. A cancelled order is an expected business outcome and does not indicate a build or application failure.

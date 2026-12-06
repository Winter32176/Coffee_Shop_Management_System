**RUN 1 ->**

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

----------------- ? Final Order ? --------------------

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

**RUN 2 ->**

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

----------------- ? Final Order ? --------------------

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

**RUN 3 ->**
> Task :com.coffeeshop.Main.main()

------------ Before change ------------
1) Hot Espresso | with water temperature 90.0 and price 1 EUR> with pressure 5.0bar > Espresso > Hot > Single > Oat milk > Sugar x2 | Total: 1.90 EUR
2) Hot Latte | with water temperature 90.0 and price 2 EUR> with amount of milk 200.0 > Latte > Hot > Soy milk > Sugar x2 > Sugar x2 | Total: 2.90 EUR

----------------- Changing Order ----------------------

--------------- Change Complete ---------------
1) Hot Espresso | with water temperature 90.0 and price 1 EUR> with pressure 5.0bar > Espresso > Hot > Single > Oat milk > Sugar x2 | Total: 1.90 EUR
2) Hot Latte | with water temperature 90.0 and price 2 EUR> with amount of milk 200.0 > Latte > Hot > Soy milk > Sugar x2 > Sugar x2 | Total: 2.90 EUR

----------------- ? Final Order ? --------------------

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

Final order status: COMPLETED

BUILD SUCCESSFUL in 473ms

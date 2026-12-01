# E-Commerce Checkout & Dynamic Pricing System (Java)

A modular, object-oriented Java application demonstrating an extensible e-commerce checkout and pricing engine. Built using the **Strategy Design Pattern** and the **Open/Closed Principle (OCP)**, it dynamically computes discounts, taxes, and delivery charges while validating inventory before confirming orders.

---

## Key Features

* **Domain Modeling:** Cleanly separated entities (`Product`, `Customer`, `CartItem`, `Cart`, `Order`) inside the `retailer` package.
* **Multiple Discount Strategies:**
  * `MembershipDiscount` – Tier-based percentage discounts (`PRIME`, `GOLD`, `SILVER`, `REGULAR`).
  * `CategoryDiscount` – Percentage markdowns on specific product categories (e.g., Electronics).
  * `VolumeDiscount` – Bulk purchase discounts when cart item quantity meets a minimum threshold.
  * `FestivalDiscount` – Flat promotional discounts above a minimum order subtotal.
* **Pluggable Pricing & Billing Engines:**
  * `StackedPricing` – Combines all eligible discounts cumulatively (capped at the cart subtotal) and applies tax and delivery rules.
  * `BestDiscountPricing` – Selects only the single highest discount available for the cart.
* **Open/Closed Extensibility:** New discount rules can be introduced by implementing the `DiscountStrategy` interface without modifying `Checkout.java`.
* **Inventory & Cart Validation:** Prevents empty-cart checkouts, verifies available stock prior to confirmation, and automatically deducts purchased stock.

---

## Project Structure

```text
JAVA_Assignment/
└── retailer/
    ├── Checkout.java      # Orchestrates validation, pricing calculation, stock deduction, and order creation
    ├── Main.java          # Entry point with sample products, customers, and checkout scenarios
    ├── Models.java        # Product, Customer, CartItem, Cart, and Order classes
    └── Strategies.java    # DiscountStrategy & PricingStrategy interfaces and concrete implementations
```

---

## Prerequisites

Before running this project, ensure you have the following installed on your machine:

* **Java Development Kit (JDK):** JDK 8 or higher (JDK 11 / 17 / 21 recommended)
* **Git:** To clone the repository
* **Environment Variables Configured:** `JAVA_HOME` set to your JDK directory and `%JAVA_HOME%\bin` (Windows) or `$JAVA_HOME/bin` (macOS/Linux) added to your system `PATH`.

Verify your Java installation by running:
```bash
java -version
javac -version
```

---

## Getting Started (Clone, Compile & Run)

### 1. Clone the Repository
Open your terminal or Command Prompt and clone the repository:
```bash
git clone https://github.com/Mallikarjun1237/JAVA_Assignment.git
cd JAVA_Assignment
```

*(Note: Ensure the `.java` source files reside inside a `retailer/` subfolder matching their `package retailer;` declaration. If they are in the root directory, move them into a `retailer` folder before compiling.)*

### 2. Compile the Source Files
From the root project directory (`JAVA_Assignment`), compile all Java files in the `retailer` package:

* **Windows (Command Prompt / PowerShell):**
  ```cmd
  javac retailer\*.java
  ```
* **macOS / Linux:**
  ```bash
  javac retailer/*.java
  ```

### 3. Run the Application
Execute the `Main` class using its fully qualified package name:
```bash
java retailer.Main
```

---

## Sample Output

Running `java retailer.Main` executes multiple checkout scenarios (Stacked Pricing, Best Discount Pricing, and Out-of-Stock validation) and prints itemized bills to the console:

```text
--------------------------------
Order ID: ORD-1
Customer: Rahul (GOLD)
Strategy: Stacked Pricing
Headphones x2 = 4000.00
T-Shirt x3 = 1500.00
Subtotal: 5500.00
Discount: -1025.00
Tax: 805.50
Delivery: 0.00
Total: 5280.50
--------------------------------
```

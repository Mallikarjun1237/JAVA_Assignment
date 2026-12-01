package retailer;

import java.util.ArrayList;
import java.util.List;

class Product {
    String id;
    String name;
    String category;
    double price;
    int stock;

    Product(String id, String name, String category, double price, int stock) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.price = price;
        this.stock = stock;
    }

    boolean hasStock(int qty) {
        return qty > 0 && stock >= qty;
    }

    void reduceStock(int qty) {
        stock -= qty;
    }
}

class Customer {
    String id;
    String name;
    String membership;

    Customer(String id, String name, String membership) {
        this.id = id;
        this.name = name;
        this.membership = membership;
    }
}

class CartItem {
    Product product;
    int quantity;

    CartItem(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    double getSubtotal() {
        return product.price * quantity;
    }
}

class Cart {
    List<CartItem> items = new ArrayList<>();

    void addProduct(Product product, int quantity) {
        for (CartItem item : items) {
            if (item.product.id.equals(product.id)) {
                item.quantity += quantity;
                return;
            }
        }
        items.add(new CartItem(product, quantity));
    }

    double getSubtotal() {
        double sum = 0;
        for (CartItem item : items) {
            sum += item.getSubtotal();
        }
        return sum;
    }

    int getTotalQuantity() {
        int total = 0;
        for (CartItem item : items) {
            total += item.quantity;
        }
        return total;
    }

    boolean isEmpty() {
        return items.isEmpty();
    }

    void clear() {
        items.clear();
    }
}

class Order {
    String orderId;
    Customer customer;
    List<CartItem> items;
    double subtotal;
    double discount;
    double tax;
    double delivery;
    double total;
    String pricingUsed;

    Order(String orderId, Customer customer, List<CartItem> items, double subtotal, double discount, double tax, double delivery, double total, String pricingUsed) {
        this.orderId = orderId;
        this.customer = customer;
        this.items = items;
        this.subtotal = subtotal;
        this.discount = discount;
        this.tax = tax;
        this.delivery = delivery;
        this.total = total;
        this.pricingUsed = pricingUsed;
    }

    void printBill() {
        System.out.println("--------------------------------");
        System.out.println("Order ID: " + orderId);
        System.out.println("Customer: " + customer.name + " (" + customer.membership + ")");
        System.out.println("Strategy: " + pricingUsed);
        for (CartItem item : items) {
            System.out.printf("%s x%d = %.2f%n", item.product.name, item.quantity, item.getSubtotal());
        }
        System.out.printf("Subtotal: %.2f%n", subtotal);
        System.out.printf("Discount: -%.2f%n", discount);
        System.out.printf("Tax: %.2f%n", tax);
        System.out.printf("Delivery: %.2f%n", delivery);
        System.out.printf("Total: %.2f%n", total);
        System.out.println("--------------------------------");
    }
}

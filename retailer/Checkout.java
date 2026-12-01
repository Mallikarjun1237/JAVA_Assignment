package retailer;

import java.util.ArrayList;
import java.util.List;

public class Checkout {
    List<DiscountStrategy> discountStrategies = new ArrayList<>();
    PricingStrategy pricingStrategy;
    int orderCount = 1;

    public Checkout(PricingStrategy pricingStrategy) {
        this.pricingStrategy = pricingStrategy;
    }

    public void addDiscountStrategy(DiscountStrategy strategy) {
        discountStrategies.add(strategy);
    }

    public void setPricingStrategy(PricingStrategy pricingStrategy) {
        this.pricingStrategy = pricingStrategy;
    }

    public Order confirmOrder(Customer customer, Cart cart) {
        if (cart.isEmpty()) {
            throw new IllegalStateException("Cart is empty");
        }
        for (CartItem item : cart.items) {
            if (!item.product.hasStock(item.quantity)) {
                throw new IllegalStateException("Not enough stock for " + item.product.name);
            }
        }

        double subtotal = cart.getSubtotal();
        double discount = pricingStrategy.calculateDiscount(cart, customer, discountStrategies);
        double afterDiscount = subtotal - discount;
        double tax = pricingStrategy.calculateTax(afterDiscount);
        double delivery = pricingStrategy.calculateDelivery(afterDiscount, customer);
        double total = afterDiscount + tax + delivery;

        List<CartItem> orderedItems = new ArrayList<>(cart.items);
        for (CartItem item : orderedItems) {
            item.product.reduceStock(item.quantity);
        }

        cart.clear();
        return new Order("ORD-" + (orderCount++), customer, orderedItems, subtotal, discount, tax, delivery, total, pricingStrategy.getName());
    }
}

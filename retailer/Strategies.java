package retailer;

import java.util.List;

interface DiscountStrategy {
    double getDiscount(Cart cart, Customer customer);
}

class MembershipDiscount implements DiscountStrategy {
    public double getDiscount(Cart cart, Customer customer) {
        double subtotal = cart.getSubtotal();
        if (customer.membership.equalsIgnoreCase("PRIME")) {
            return subtotal * 0.15;
        } else if (customer.membership.equalsIgnoreCase("GOLD")) {
            return subtotal * 0.10;
        } else if (customer.membership.equalsIgnoreCase("SILVER")) {
            return subtotal * 0.05;
        }
        return 0;
    }
}

class CategoryDiscount implements DiscountStrategy {
    String category;
    double rate;

    CategoryDiscount(String category, double rate) {
        this.category = category;
        this.rate = rate;
    }

    public double getDiscount(Cart cart, Customer customer) {
        double discount = 0;
        for (CartItem item : cart.items) {
            if (item.product.category.equalsIgnoreCase(category)) {
                discount += item.getSubtotal() * rate;
            }
        }
        return discount;
    }
}

class VolumeDiscount implements DiscountStrategy {
    int minQty;
    double rate;

    VolumeDiscount(int minQty, double rate) {
        this.minQty = minQty;
        this.rate = rate;
    }

    public double getDiscount(Cart cart, Customer customer) {
        if (cart.getTotalQuantity() >= minQty) {
            return cart.getSubtotal() * rate;
        }
        return 0;
    }
}

class FestivalDiscount implements DiscountStrategy {
    double flatAmount;
    double minOrder;

    FestivalDiscount(double flatAmount, double minOrder) {
        this.flatAmount = flatAmount;
        this.minOrder = minOrder;
    }

    public double getDiscount(Cart cart, Customer customer) {
        if (cart.getSubtotal() >= minOrder) {
            return flatAmount;
        }
        return 0;
    }
}

interface PricingStrategy {
    String getName();
    double calculateDiscount(Cart cart, Customer customer, List<DiscountStrategy> strategies);
    double calculateTax(double amount);
    double calculateDelivery(double amount, Customer customer);
}

class StackedPricing implements PricingStrategy {
    double taxRate;

    StackedPricing(double taxRate) {
        this.taxRate = taxRate;
    }

    public String getName() {
        return "Stacked Pricing";
    }

    public double calculateDiscount(Cart cart, Customer customer, List<DiscountStrategy> strategies) {
        double total = 0;
        for (DiscountStrategy s : strategies) {
            total += s.getDiscount(cart, customer);
        }
        return Math.min(total, cart.getSubtotal());
    }

    public double calculateTax(double amount) {
        return amount * taxRate;
    }

    public double calculateDelivery(double amount, Customer customer) {
        if (customer.membership.equalsIgnoreCase("PRIME") || amount >= 1000) {
            return 0;
        }
        return 60;
    }
}

class BestDiscountPricing implements PricingStrategy {
    double taxRate;

    BestDiscountPricing(double taxRate) {
        this.taxRate = taxRate;
    }

    public String getName() {
        return "Best Discount Pricing";
    }

    public double calculateDiscount(Cart cart, Customer customer, List<DiscountStrategy> strategies) {
        double best = 0;
        for (DiscountStrategy s : strategies) {
            double d = s.getDiscount(cart, customer);
            if (d > best) {
                best = d;
            }
        }
        return Math.min(best, cart.getSubtotal());
    }

    public double calculateTax(double amount) {
        return amount * taxRate;
    }

    public double calculateDelivery(double amount, Customer customer) {
        if (customer.membership.equalsIgnoreCase("PRIME") || customer.membership.equalsIgnoreCase("GOLD") || amount >= 1500) {
            return 0;
        }
        return 50;
    }
}

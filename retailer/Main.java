package retailer;

public class Main {
    public static void main(String[] args) {
        Product laptop = new Product("P1", "Laptop", "Electronics", 50000, 5);
        Product headphones = new Product("P2", "Headphones", "Electronics", 2000, 10);
        Product tshirt = new Product("P3", "T-Shirt", "Clothing", 500, 20);
        Product book = new Product("P4", "Java Book", "Books", 400, 3);

        Customer c1 = new Customer("C1", "Rahul", "GOLD");
        Customer c2 = new Customer("C2", "Amit", "REGULAR");
        Customer c3 = new Customer("C3", "Sneha", "PRIME");

        Checkout checkout = new Checkout(new StackedPricing(0.18));
        checkout.addDiscountStrategy(new MembershipDiscount());
        checkout.addDiscountStrategy(new CategoryDiscount("Electronics", 0.05));
        checkout.addDiscountStrategy(new VolumeDiscount(5, 0.05));

        Cart cart1 = new Cart();
        cart1.addProduct(headphones, 2);
        cart1.addProduct(tshirt, 3);
        Order o1 = checkout.confirmOrder(c1, cart1);
        o1.printBill();

        checkout.setPricingStrategy(new BestDiscountPricing(0.18));
        checkout.addDiscountStrategy(new FestivalDiscount(300, 1000));

        Cart cart2 = new Cart();
        cart2.addProduct(tshirt, 2);
        cart2.addProduct(book, 1);
        Order o2 = checkout.confirmOrder(c2, cart2);
        o2.printBill();

        checkout.setPricingStrategy(new StackedPricing(0.25));
        checkout.addDiscountStrategy(new CategoryDiscount("Books", 0.1));
        checkout.addDiscountStrategy(new CategoryDiscount("Home accessories", 0.15));
        checkout.addDiscountStrategy(new VolumeDiscount(3, 0.1));
        Cart cart4=new Cart();
        cart4.addProduct(book, 2);
        cart4.addProduct(laptop, 1);
        cart4.addProduct(headphones, 1);
        Order o4 = checkout.confirmOrder(c3, cart4);
        o4.printBill();

        Cart cart3 = new Cart();
        cart3.addProduct(laptop, 10);
        try {
            checkout.confirmOrder(c2, cart3);
        } catch (IllegalStateException e) {
            System.out.println("Order failed: " + e.getMessage());
        }
        o1.printBill();
    }
}

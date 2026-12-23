
interface Product {
    void display();
}

// Factory Method
class Electronics implements Product {
    public void display() {
        System.out.println("Electronics product created");
    }
}

class Clothing implements Product {
    public void display() {
        System.out.println("Clothing product created");
    }
}

class ProductFactory {
    public static Product createProduct(String type) {

        if (type.equalsIgnoreCase("electronics")) {
            return new Electronics();
        }

        return new Clothing();
    }
}

// Abstract Factory
interface ProductFamilyFactory {
    Product createProduct();
}

class ElectronicsFactory implements ProductFamilyFactory {
    public Product createProduct() {
        return new Electronics();
    }
}

class ClothingFactory implements ProductFamilyFactory {
    public Product createProduct() {
        return new Clothing();
    }
}

// Builder
class Order {
    String product;
    String payment;
    String delivery;

    void display() {
        System.out.println("Product: " + product);
        System.out.println("Payment: " + payment);
        System.out.println("Delivery: " + delivery);
    }
}

class OrderBuilder {

    private Order order = new Order();

    OrderBuilder setProduct(String product) {
        order.product = product;
        return this;
    }

    OrderBuilder setPayment(String payment) {
        order.payment = payment;
        return this;
    }

    OrderBuilder setDelivery(String delivery) {
        order.delivery = delivery;
        return this;
    }

    Order build() {
        return order;
    }
}

public class CreationalPatternsDemo {

    public static void main(String[] args) {

        System.out.println("CREATIONAL DESIGN PATTERNS");

        System.out.println("\nFACTORY METHOD");
        Product p1 = ProductFactory.createProduct("electronics");
        p1.display();

        System.out.println("\nABSTRACT FACTORY");
        ProductFamilyFactory factory = new ClothingFactory();
        Product p2 = factory.createProduct();
        p2.display();

        System.out.println("\nBUILDER PATTERN");
        Order order = new OrderBuilder()
                .setProduct("Laptop")
                .setPayment("UPI")
                .setDelivery("Home Delivery")
                .build();

        order.display();
    }
}

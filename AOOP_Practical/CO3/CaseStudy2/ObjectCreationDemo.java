
class AppConfig {

    private static AppConfig instance;

    private AppConfig() {
    }

    public static AppConfig getInstance() {
        if (instance == null) {
            instance = new AppConfig();
        }
        return instance;
    }

    void display() {
        System.out.println("Singleton configuration object");
    }
}

// Prototype
class Product implements Cloneable {

    String name;

    Product(String name) {
        this.name = name;
    }

    public Product clone() {
        try {
            return (Product) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }
}

// Object Pool
class ProductPool {

    private String product = "Reusable Product";

    public String getProduct() {
        return product;
    }
}

// Dependency Injection
class OrderService {

    private String paymentMethod;

    OrderService(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    void process() {
        System.out.println("Payment using: " + paymentMethod);
    }
}

public class ObjectCreationDemo {

    public static void main(String[] args) {

        System.out.println("OBJECT CREATION PATTERNS");

        // Singleton
        AppConfig config = AppConfig.getInstance();
        config.display();

        // Prototype
        Product original = new Product("Laptop");
        Product copy = original.clone();

        System.out.println("Original: " + original.name);
        System.out.println("Cloned: " + copy.name);

        // Object Pool
        ProductPool pool = new ProductPool();

        System.out.println("Object Pool: " +
                pool.getProduct());

        // Dependency Injection
        OrderService service =
                new OrderService("UPI");

        service.process();
    }
}


interface PaymentMethod {
    void pay();
}

class CreditCard implements PaymentMethod {
    public void pay() {
        System.out.println("Payment: Credit Card");
    }
}

class UPI implements PaymentMethod {
    public void pay() {
        System.out.println("Payment: UPI");
    }
}

class Cash implements PaymentMethod {
    public void pay() {
        System.out.println("Payment: Cash");
    }
}

interface DeliveryMethod {
    void deliver();
}

class HomeDelivery implements DeliveryMethod {
    public void deliver() {
        System.out.println("Delivery: Home Delivery");
    }
}

class ExpressDelivery implements DeliveryMethod {
    public void deliver() {
        System.out.println("Delivery: Express Delivery");
    }
}

class StorePickup implements DeliveryMethod {
    public void deliver() {
        System.out.println("Delivery: Store Pickup");
    }
}

class CourierDelivery implements DeliveryMethod {
    public void deliver() {
        System.out.println("Delivery: Courier Delivery");
    }
}

class Order {
    private PaymentMethod payment;
    private DeliveryMethod delivery;

    Order(PaymentMethod payment, DeliveryMethod delivery) {
        this.payment = payment;
        this.delivery = delivery;
    }

    void processOrder() {
        payment.pay();
        delivery.deliver();
        System.out.println("Order completed");
    }
}

public class CompositionVsInheritanceDemo {

    public static void main(String[] args) {

        System.out.println("INHERITANCE VS COMPOSITION");

        int combinations = 3 * 4;

        System.out.println("Payment methods: 3");
        System.out.println("Delivery methods: 4");
        System.out.println("Total combinations: " + combinations);

        System.out.println("\nCOMPOSITION APPROACH");

        Order order = new Order(
                new UPI(),
                new ExpressDelivery()
        );

        order.processOrder();

        System.out.println("\nComposition allows independent changes.");
    }
}


import java.util.ArrayList;
import java.util.List;

interface PaymentStrategy {
    void pay(double amount);
}

class CardPayment implements PaymentStrategy {
    @Override
    public void pay(double amount) {
        System.out.println("Paid Rs. " + amount + " using Credit Card");
    }
}

class UpiPayment implements PaymentStrategy {
    @Override
    public void pay(double amount) {
        System.out.println("Paid Rs. " + amount + " using UPI");
    }
}

class PaymentFactory {
    public static PaymentStrategy createPayment(String type) {

        if (type.equalsIgnoreCase("card")) {
            return new CardPayment();
        } else if (type.equalsIgnoreCase("upi")) {
            return new UpiPayment();
        }

        throw new IllegalArgumentException(
                "Unsupported payment type: " + type);
    }
}

interface BillingObserver {
    void update(String message);
}

class EmailNotifier implements BillingObserver {
    @Override
    public void update(String message) {
        System.out.println("Email notification: " + message);
    }
}

class SmsNotifier implements BillingObserver {
    @Override
    public void update(String message) {
        System.out.println("SMS notification: " + message);
    }
}

class HospitalBillingService {
    private final PaymentStrategy paymentStrategy;
    private final List<BillingObserver> observers = new ArrayList<>();

    public HospitalBillingService(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }

    public void addObserver(BillingObserver observer) {
        observers.add(observer);
    }

    public void completeBill(double amount) {

        paymentStrategy.pay(amount);

        for (BillingObserver observer : observers) {
            observer.update("Hospital bill paid successfully.");
        }
    }
}

public class DIP_PatternsDemo {
    public static void main(String[] args) {

        PaymentStrategy payment =
                PaymentFactory.createPayment("upi");

        HospitalBillingService billing =
                new HospitalBillingService(payment);

        billing.addObserver(new EmailNotifier());
        billing.addObserver(new SmsNotifier());

        System.out.println("HOSPITAL BILLING SYSTEM");

        billing.completeBill(2500);
    }
}

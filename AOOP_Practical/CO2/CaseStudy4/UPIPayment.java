import java.util.UUID;
public class UPIPayment implements PaymentProcessor {

    @Override
    public String processPayment(double amount) {

        if (amount <= 0) {
            throw new IllegalArgumentException(
                "Amount must be greater than zero"
            );
        }

        String transactionId = UUID.randomUUID().toString();

        System.out.println("Payment Method: UPI");
        System.out.println("Amount: Rs. " + amount);
        System.out.println("Transaction ID: " + transactionId);

        return "SUCCESS";
    }
}

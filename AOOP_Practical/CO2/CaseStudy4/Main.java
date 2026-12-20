
public class Main {

    public static void main(String[] args) {

        PaymentProcessor creditCard = new CreditCardPayment();
        PaymentProcessor upi = new UPIPayment();
        PaymentProcessor netBanking = new NetBankingPayment();

        System.out.println("===== E-COMMERCE PAYMENT SYSTEM =====");

        System.out.println("\n--- Credit Card Payment ---");
        System.out.println("Status: " +
            creditCard.processPayment(1500));

        System.out.println("\n--- UPI Payment ---");
        System.out.println("Status: " +
            upi.processPayment(2000));

        System.out.println("\n--- Net Banking Payment ---");
        System.out.println("Status: " +
            netBanking.processPayment(3000));

        System.out.println("\nAll payments processed successfully!");
    }
}

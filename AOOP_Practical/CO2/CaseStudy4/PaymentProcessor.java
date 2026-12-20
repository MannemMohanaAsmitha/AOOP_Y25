
/**
 * Common contract for all payment methods.
 */
public interface PaymentProcessor {

    /**
     * Preconditions:
     * Amount must be greater than zero.
     *
     * Postconditions:
     * Returns SUCCESS when payment is successful.
     * Generates a unique transaction ID.
     *
     * @param amount payment amount
     * @return payment status
     */
    String processPayment(double amount);
}

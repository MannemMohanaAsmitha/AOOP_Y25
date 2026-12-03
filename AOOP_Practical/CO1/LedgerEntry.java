
import java.time.LocalDateTime;

public class LedgerEntry {

    private final String transactionId;
    private final String transactionType;
    private final Money amount;
    private final LocalDateTime timestamp;

    public LedgerEntry(String transactionId,
                       String transactionType,
                       Money amount) {

        if (transactionId == null || transactionId.isBlank()) {
            throw new IllegalArgumentException("Invalid transaction ID");
        }

        if (transactionType == null || transactionType.isBlank()) {
            throw new IllegalArgumentException("Invalid transaction type");
        }

        if (amount == null || !amount.isPositive()) {
            throw new IllegalArgumentException("Invalid amount");
        }

        this.transactionId = transactionId;
        this.transactionType = transactionType;
        this.amount = amount;
        this.timestamp = LocalDateTime.now();
    }

    public String getTransactionId() {
        return transactionId;
    }

    public String getTransactionType() {
        return transactionType;
    }

    public Money getAmount() {
        return amount;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void displayEntry() {
        System.out.println("Transaction ID: " + transactionId);
        System.out.println("Type: " + transactionType);
        System.out.println("Amount: Rs. " +
            amount.getAmountInPaise() / 100.0);
        System.out.println("Date: " + timestamp);
    }
}

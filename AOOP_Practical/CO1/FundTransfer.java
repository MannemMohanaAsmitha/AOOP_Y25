
import java.util.UUID;

public class FundTransfer {

    private final String transferId;
    private final BankAccount source;
    private final BankAccount destination;
    private final Money amount;

    public FundTransfer(BankAccount source,
                        BankAccount destination,
                        Money amount) {

        if (source == null || destination == null || amount == null) {
            throw new IllegalArgumentException("Invalid transfer details");
        }

        if (source == destination) {
            throw new IllegalArgumentException(
                "Cannot transfer to the same account");
        }

        if (!amount.isPositive()) {
            throw new IllegalArgumentException(
                "Transfer amount must be positive");
        }

        if (!source.getBalance().getCurrency()
                .equals(destination.getBalance().getCurrency())
            || !source.getBalance().getCurrency()
                .equals(amount.getCurrency())) {
            throw new IllegalArgumentException("Currency mismatch");
        }

        if (source.getStatus() != AccountStatus.ACTIVE ||
            destination.getStatus() != AccountStatus.ACTIVE) {
            throw new IllegalStateException("Both accounts must be active");
        }

        this.transferId = UUID.randomUUID().toString();
        this.source = source;
        this.destination = destination;
        this.amount = amount;
    }

    public void transfer() {

        source.withdraw(amount);

        try {
            destination.deposit(amount);

            System.out.println("Transfer Successful!");
            System.out.println("Transfer ID: " + transferId);

        } catch (RuntimeException e) {

            // Return money to the source account
            source.deposit(amount);

            System.out.println("Transfer Failed!");
            throw e;
        }
    }
}

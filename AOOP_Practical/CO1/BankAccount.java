
public class BankAccount {

    private final String accountNumber;
    private Money balance;
    private final Money overdraftLimit;
    private AccountStatus status;

    public BankAccount(String accountNumber,
                       Money balance,
                       Money overdraftLimit) {

        if (accountNumber == null || accountNumber.isBlank()) {
            throw new IllegalArgumentException("Invalid account number");
        }

        if (balance == null || overdraftLimit == null) {
            throw new IllegalArgumentException("Money values cannot be null");
        }

        if (!balance.getCurrency().equals(overdraftLimit.getCurrency())) {
            throw new IllegalArgumentException("Currency mismatch");
        }

        if (balance.getAmountInPaise() < 0 ||
            overdraftLimit.getAmountInPaise() < 0) {
            throw new IllegalArgumentException("Invalid balance or limit");
        }

        this.accountNumber = accountNumber;
        this.balance = balance;
        this.overdraftLimit = overdraftLimit;
        this.status = AccountStatus.ACTIVE;
    }

    public void deposit(Money amount) {

        checkActive();
        checkPositive(amount);

        balance = balance.add(amount);
    }

    public void withdraw(Money amount) {

        checkActive();
        checkPositive(amount);

        Money newBalance = balance.subtract(amount);

        if (newBalance.getAmountInPaise() <
            -overdraftLimit.getAmountInPaise()) {
            throw new IllegalStateException("Overdraft limit exceeded");
        }

        balance = newBalance;
    }

    public void freeze() {
        checkActive();
        status = AccountStatus.FROZEN;
    }

    public void unfreeze() {

        if (status != AccountStatus.FROZEN) {
            throw new IllegalStateException("Account is not frozen");
        }

        status = AccountStatus.ACTIVE;
    }

    public void close() {

        checkActive();

        if (balance.getAmountInPaise() != 0) {
            throw new IllegalStateException("Balance must be zero");
        }

        status = AccountStatus.CLOSED;
    }

    public Money getBalance() {
        return balance;
    }

    public AccountStatus getStatus() {
        return status;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    private void checkActive() {
        if (status != AccountStatus.ACTIVE) {
            throw new IllegalStateException("Account is not active");
        }
    }

    private void checkPositive(Money amount) {
        if (amount == null || !amount.isPositive()) {
            throw new IllegalArgumentException("Amount must be positive");
        }

        if (!balance.getCurrency().equals(amount.getCurrency())) {
            throw new IllegalArgumentException("Currency mismatch");
        }
    }
}

class BankAccount {
    private double balance;
    private double overdraftLimit;
    private boolean frozen;
    private boolean closed;

    BankAccount(double balance, double overdraftLimit) {
        if (balance < 0 || overdraftLimit < 0) {
            throw new IllegalArgumentException("Invalid account values");
        }
        this.balance = balance;
        this.overdraftLimit = overdraftLimit;
    }

    void deposit(double amount) {
        checkAmount(amount);
        if (closed)
            throw new IllegalStateException("Account is closed");

        balance += amount;
        System.out.println("Deposited: " + amount);
    }

    void withdraw(double amount) {
        checkAmount(amount);

        if (frozen || closed)
            throw new IllegalStateException("Account cannot withdraw");

        if (balance - amount < -overdraftLimit)
            throw new IllegalArgumentException("Overdraft limit exceeded");

        balance -= amount;
        System.out.println("Withdrawn: " + amount);
    }

    void freeze() {
        if (closed)
            throw new IllegalStateException("Closed account");
        frozen = true;
        System.out.println("Account frozen");
    }

    void unfreeze() {
        if (closed)
            throw new IllegalStateException("Closed account");
        frozen = false;
        System.out.println("Account unfrozen");
    }

    void close() {
        if (balance != 0)
            throw new IllegalStateException("Balance must be zero to close");
        closed = true;
        System.out.println("Account closed");
    }

    double getBalance() {
        return balance;
    }

    private void checkAmount(double amount) {
        if (amount <= 0)
            throw new IllegalArgumentException("Amount must be positive");
    }
}

public class BankAccountOperations {
    public static void main(String[] args) {

    System.out.println("BANK ACCOUNT OPERATIONS");

    BankAccount account = new BankAccount(5000, 2000);

    account.deposit(1000);
    account.withdraw(2000);

    account.freeze();
    account.unfreeze();

    account.withdraw(4000);

    try {
        account.deposit(0);
    } catch (IllegalArgumentException e) {
        System.out.println("Invalid transaction rejected");
    }

    account.close();
}
}
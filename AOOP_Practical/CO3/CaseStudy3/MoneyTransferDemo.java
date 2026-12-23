class Account {
    private String accountNumber;
    private double balance;

    Account(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    void debit(double amount) {
        if (amount <= 0 || balance < amount)
            throw new IllegalArgumentException("Invalid transfer");
        balance -= amount;
    }

    void credit(double amount) {
        balance += amount;
    }

    double getBalance() {
        return balance;
    }

    void restoreBalance(double amount) {
        balance = amount;
    }
}

class MoneyTransfer {
    synchronized void transfer(Account from, Account to,
                               double amount, boolean simulateFailure) {

        double oldFrom = from.getBalance();
        double oldTo = to.getBalance();

        try {
            from.debit(amount);
            System.out.println("Amount debited from Account A");

            if (simulateFailure)
                throw new RuntimeException("System failure occurred");

            to.credit(amount);
            System.out.println("Amount credited to Account B");
            System.out.println("Transfer successful");

        } catch (RuntimeException e) {
            from.restoreBalance(oldFrom);
            to.restoreBalance(oldTo);
            System.out.println("Transfer failed: " + e.getMessage());
            System.out.println("Transaction rolled back");
        }
    }
}

public class MoneyTransferDemo {
    public static void main(String[] args) {

        System.out.println("MONEY TRANSFER SYSTEM");

        Account a = new Account("A101", 10000);
        Account b = new Account("B101", 5000);

        MoneyTransfer transfer = new MoneyTransfer();

        System.out.println("\nBEFORE TRANSFER");
        System.out.println("Account A: " + a.getBalance());
        System.out.println("Account B: " + b.getBalance());

        System.out.println("\nSIMULATING FAILURE");
        transfer.transfer(a, b, 5000, true);

        System.out.println("\nAFTER ROLLBACK");
        System.out.println("Account A: " + a.getBalance());
        System.out.println("Account B: " + b.getBalance());

        System.out.println("\nSUCCESSFUL TRANSFER");
        transfer.transfer(a, b, 5000, false);

        System.out.println("\nFINAL BALANCES");
        System.out.println("Account A: " + a.getBalance());
        System.out.println("Account B: " + b.getBalance());
    }
}
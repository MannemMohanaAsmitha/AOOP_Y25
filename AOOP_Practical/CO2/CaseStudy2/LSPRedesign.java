
interface BankAccount {

    void deposit(double amount);

    double getBalance();
}

interface Withdrawable {
    void withdraw(double amount);
}

class SavingsAccountNew implements BankAccount, Withdrawable {

    private double balance;

    SavingsAccountNew(double balance) {
        this.balance = balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Savings deposit successful");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Savings withdrawal successful");
        } else {
            System.out.println("Invalid withdrawal");
        }
    }

    public double getBalance() {
        return balance;
    }
}

class CurrentAccountNew implements BankAccount, Withdrawable {

    private double balance;
    private final double overdraftLimit = 5000;

    CurrentAccountNew(double balance) {
        this.balance = balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Current deposit successful");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance + overdraftLimit) {
            balance -= amount;
            System.out.println("Current withdrawal successful");
        } else {
            System.out.println("Overdraft limit exceeded");
        }
    }

    public double getBalance() {
        return balance;
    }
}

class FixedDepositAccountNew implements BankAccount {

    private double balance;

    FixedDepositAccountNew(double balance) {
        this.balance = balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Fixed deposit successful");
        }
    }

    public double getBalance() {
        return balance;
    }

    public void calculateInterest() {
        balance += balance * 0.07;
        System.out.println("FD interest calculated");
    }
}

public class LSPRedesign {

    public static void main(String[] args) {

        BankAccount savings = new SavingsAccountNew(10000);
        BankAccount current = new CurrentAccountNew(15000);
        BankAccount fixed = new FixedDepositAccountNew(20000);

        System.out.println("SAVINGS ACCOUNT");
        savings.deposit(2000);
        ((Withdrawable) savings).withdraw(3000);
        System.out.println("Balance: " + savings.getBalance());

        System.out.println("\nCURRENT ACCOUNT");
        current.deposit(1000);
        ((Withdrawable) current).withdraw(18000);
        System.out.println("Balance: " + current.getBalance());

        System.out.println("\nFIXED DEPOSIT ACCOUNT");
        fixed.deposit(2000);
        System.out.println("Balance: " + fixed.getBalance());
    }
}

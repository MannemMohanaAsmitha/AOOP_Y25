
public class Main {
    public static void main(String[] args) {

        System.out.println("===== SAVINGS ACCOUNT =====");
        BankAccount savings = new SavingsAccount("Susheel", 10000);
        savings.deposit(2000);
        savings.withdraw(3000);
        savings.displayBalance();

        System.out.println("\n===== CURRENT ACCOUNT =====");
        BankAccount current = new CurrentAccount("Rahul", 15000);
        current.withdraw(18000);
        current.displayBalance();

        System.out.println("\n===== FIXED DEPOSIT ACCOUNT =====");
        BankAccount fixed = new FixedDepositAccount("Amit", 20000);

        try {
            fixed.withdraw(5000);
        } catch (UnsupportedOperationException e) {
            System.out.println("Error: " + e.getMessage());
        }

        fixed.displayBalance();
    }
}

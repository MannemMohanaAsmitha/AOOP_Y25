
public class LSPTest {

    // Common test method for all bank accounts
    public static void testDeposit(BankAccount account) {

        double oldBalance = account.getBalance();

        account.deposit(1000);

        double newBalance = account.getBalance();

        if (newBalance == oldBalance + 1000) {
            System.out.println("PASS: Deposit test successful");
        } else {
            System.out.println("FAIL: Deposit test failed");
        }
    }

    public static void main(String[] args) {

        System.out.println("SAVINGS ACCOUNT TEST");
        BankAccount savings = new SavingsAccountNew(5000);
        testDeposit(savings);

        System.out.println("\nCURRENT ACCOUNT TEST");
        BankAccount current = new CurrentAccountNew(10000);
        testDeposit(current);

        System.out.println("\nFIXED DEPOSIT ACCOUNT TEST");
        BankAccount fixed = new FixedDepositAccountNew(20000);
        testDeposit(fixed);

        System.out.println("\nWITHDRAWAL TEST");

        Withdrawable account = new SavingsAccountNew(5000);
        account.withdraw(1000);

        System.out.println("\nALL TESTS COMPLETED");
    }
}

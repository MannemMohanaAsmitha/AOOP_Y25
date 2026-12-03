
public class Main {
    public static void main(String[] args) {

        // Create two bank accounts
        Money initialA = new Money(1000000, "INR"); // Rs. 10,000
        Money initialB = new Money(500000, "INR");  // Rs. 5,000
        Money limit = new Money(200000, "INR");     // Rs. 2,000

        BankAccount accountA =
            new BankAccount("ACC101", initialA, limit);

        BankAccount accountB =
            new BankAccount("ACC102", initialB, limit);

        System.out.println("===== BANK ACCOUNT DETAILS =====");
        System.out.println("Account A: " + formatMoney(accountA.getBalance()));
        System.out.println("Account B: " + formatMoney(accountB.getBalance()));

        // Deposit Rs. 1,000
        accountA.deposit(new Money(100000, "INR"));
        System.out.println("\nAfter depositing Rs. 1,000:");
        System.out.println("Account A: " + formatMoney(accountA.getBalance()));

        // Withdraw Rs. 500
        accountA.withdraw(new Money(50000, "INR"));
        System.out.println("\nAfter withdrawing Rs. 500:");
        System.out.println("Account A: " + formatMoney(accountA.getBalance()));

        // Freeze and unfreeze account
        accountA.freeze();
        System.out.println("\nAccount Status: " + accountA.getStatus());

        accountA.unfreeze();
        System.out.println("Account Status: " + accountA.getStatus());

        // Transfer Rs. 5,000 from A to B
        FundTransfer transfer = new FundTransfer(
            accountA,
            accountB,
            new Money(500000, "INR")
        );

        transfer.transfer();

        System.out.println("\n===== FINAL BALANCES =====");
        System.out.println("Account A: " + formatMoney(accountA.getBalance()));
        System.out.println("Account B: " + formatMoney(accountB.getBalance()));

        // Create ledger entries
        System.out.println("\n===== TRANSACTION HISTORY =====");

        LedgerEntry entry1 =
            new LedgerEntry("TXN101", "DEPOSIT", new Money(100000, "INR"));

        LedgerEntry entry2 =
            new LedgerEntry("TXN102", "WITHDRAWAL", new Money(50000, "INR"));

        LedgerEntry entry3 =
            new LedgerEntry("TXN103", "FUND TRANSFER", new Money(500000, "INR"));

        entry1.displayEntry();
        System.out.println();

        entry2.displayEntry();
        System.out.println();

        entry3.displayEntry();
    }

    public static String formatMoney(Money money) {
        return "Rs. " + String.format(
            "%.2f", money.getAmountInPaise() / 100.0
        );
    }
}

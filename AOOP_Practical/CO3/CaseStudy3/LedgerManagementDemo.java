import java.util.ArrayList;

class LedgerEntry {
    private final String transactionId;
    private final String transactionType;
    private final double amount;
    private final String timestamp;

    LedgerEntry(String id, String type, double amount, String time) {
        this.transactionId = id;
        this.transactionType = type;
        this.amount = amount;
        this.timestamp = time;
    }

    void display() {
        System.out.println(transactionId + " | " +
                transactionType + " | " +
                amount + " | " + timestamp);
    }
}

public class LedgerManagementDemo {
    public static void main(String[] args) {

        System.out.println("BANK LEDGER MANAGEMENT");

        ArrayList<LedgerEntry> ledger = new ArrayList<>();

        ledger.add(new LedgerEntry("T101", "Deposit", 5000, "10:00 AM"));
        ledger.add(new LedgerEntry("T102", "Withdrawal", 1000, "10:30 AM"));
        ledger.add(new LedgerEntry("T103", "Deposit", 2000, "11:00 AM"));

        System.out.println("TRANSACTION HISTORY");
        System.out.println("ID | Type | Amount | Time");

        for (LedgerEntry entry : ledger) {
            entry.display();
        }

        double balance = 0;

        balance += 5000;
        balance -= 1000;
        balance += 2000;

        System.out.println("Final Balance: " + balance);
        System.out.println("Ledger records are immutable.");
    }
}
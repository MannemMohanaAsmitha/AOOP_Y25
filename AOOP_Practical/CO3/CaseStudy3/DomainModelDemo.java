class BankAccount {
    String accountNumber;
    double balance;

    BankAccount(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }
}

class AccountNumber {
    String number;

    AccountNumber(String number) {
        this.number = number;
    }
}

class Money {
    double amount;
    String currency;

    Money(double amount, String currency) {
        this.amount = amount;
        this.currency = currency;
    }
}

class LedgerEntry {
    int entryId;
    double amount;

    LedgerEntry(int entryId, double amount) {
        this.entryId = entryId;
        this.amount = amount;
    }
}

class OverdraftLimit {
    double limit;

    OverdraftLimit(double limit) {
        this.limit = limit;
    }
}

class FundTransfer {
    int transferId;
    double amount;

    FundTransfer(int transferId, double amount) {
        this.transferId = transferId;
        this.amount = amount;
    }
}

public class DomainModelDemo {
    public static void main(String[] args) {

        System.out.println("ENTITIES AND VALUE OBJECTS");

        BankAccount account = new BankAccount("ACC101", 5000);
        AccountNumber number = new AccountNumber("ACC101");
        Money money = new Money(1000, "INR");
        LedgerEntry entry = new LedgerEntry(1, 1000);
        OverdraftLimit limit = new OverdraftLimit(2000);
        FundTransfer transfer = new FundTransfer(101, 1500);

        System.out.println("Bank Account: Entity - " + account.accountNumber);
        System.out.println("Account Number: Value Object - " + number.number);
        System.out.println("Money: Value Object - " + money.amount + " " + money.currency);
        System.out.println("Ledger Entry: Entity - " + entry.entryId);
        System.out.println("Overdraft Limit: Value Object - " + limit.limit);
        System.out.println("Fund Transfer: Entity - " + transfer.transferId);
    }
}
public class BankAccountDemo {
    public static void main(String[] args) {

        System.out.println("BANKING DOMAIN INVARIANTS");

        System.out.println("1. Account number must be unique.");
        System.out.println("2. Transaction amount must be positive.");
        System.out.println("3. Balance must respect overdraft limit.");
        System.out.println("4. Frozen accounts cannot allow withdrawals.");
        System.out.println("5. Closed accounts cannot accept transactions.");
        System.out.println("6. Balance must match transaction history.");

    }
}
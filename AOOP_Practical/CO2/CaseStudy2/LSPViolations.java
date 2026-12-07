
class NormalAccount {

    protected double balance = 10000;

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawal successful");
        } else {
            System.out.println("Invalid withdrawal");
        }
    }
}

// Violation 1: Unexpected exception
class ExceptionAccount extends NormalAccount {

    @Override
    public void withdraw(double amount) {
        throw new UnsupportedOperationException(
            "Withdrawal not supported"
        );
    }
}

// Violation 2: Empty overridden method
class EmptyAccount extends NormalAccount {

    @Override
    public void withdraw(double amount) {
        // Empty implementation
    }
}

// Violation 3: Additional precondition
class RestrictedAccount extends NormalAccount {

    @Override
    public void withdraw(double amount) {

        if (amount > 5000) {
            System.out.println("Amount exceeds limit");
            return;
        }

        super.withdraw(amount);
    }
}

// Main class
public class LSPViolations {

    public static void main(String[] args) {

        System.out.println("1. Unexpected Exception");
        NormalAccount a1 = new ExceptionAccount();

        try {
            a1.withdraw(2000);
        } catch (UnsupportedOperationException e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("\n2. Empty Method");
        NormalAccount a2 = new EmptyAccount();
        a2.withdraw(2000);
        System.out.println("No withdrawal performed");

        System.out.println("\n3. Additional Preconditions");
        NormalAccount a3 = new RestrictedAccount();
        a3.withdraw(7000);

        System.out.println("\n4. instanceof Check");

        NormalAccount a4 = new ExceptionAccount();

        if (a4 instanceof ExceptionAccount) {
            System.out.println("ExceptionAccount detected");
        }
    }
}

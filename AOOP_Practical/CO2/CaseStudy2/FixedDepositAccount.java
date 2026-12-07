
class FixedDepositAccount extends BankAccount {

    FixedDepositAccount(String accountHolder, double balance) {
        super(accountHolder, balance);
    }

    @Override
    public void withdraw(double amount) {
        throw new UnsupportedOperationException(
            "Withdrawal is not allowed before maturity!"
        );
    }

    public void calculateInterest() {
        double interest = balance * 0.07;
        balance += interest;

        System.out.println("Fixed Deposit interest added: " + interest);
    }
}

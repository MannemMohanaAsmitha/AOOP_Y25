
class SavingsAccount extends BankAccount {

    SavingsAccount(String accountHolder, double balance) {
        super(accountHolder, balance);
    }

    public void addInterest() {
        double interest = balance * 0.04;
        balance += interest;

        System.out.println("Interest added: " + interest);
    }
}

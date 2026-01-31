public class SavingsAccount extends BankAccount {
    private double interestRate;

    public SavingsAccount(String accNo, String name, double rate) {
        super(accNo, name);
        this.interestRate = rate;
    }

    public void applyInterest() {
        balance += balance * interestRate;
    }

    @Override
    public String getAccountDetails() {
        return "Savings Account #" + accountNumber +
               ", Balance: $" + balance +
               ", Rate: " + (interestRate * 100) + "%";
    }
}


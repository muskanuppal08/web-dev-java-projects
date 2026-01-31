public class CheckingAccount extends BankAccount {
    private double overdraftLimit;

    public CheckingAccount(String accNo, String name, double limit) {
        super(accNo, name);
        this.overdraftLimit = limit;
    }

    @Override
    public void withdraw(double amount) {
        if (amount > 0 && balance - amount >= -overdraftLimit) {
            balance -= amount;
            System.out.println("Overdraft used!");
        } else {
            System.out.println("Overdraft limit exceeded.");
        }
    }

    @Override
    public String getAccountDetails() {
        return "Checking Account #" + accountNumber +
               ", Balance: $" + balance +
               ", Limit: $" + overdraftLimit;
    }
}

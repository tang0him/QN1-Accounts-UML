public class CurrentAccount extends Account {
    private double overdraft;

    public CurrentAccount(String accountNo, double opening, double overdraft) {
        super(accountNo, opening);
        this.overdraft = overdraft;
    }

    @Override
    public boolean withdraw(double amount) {
        // Balance may go negative, but only up to the overdraft limit
        if (amount <= 0) {
            return false;
        }
        if (balance - amount < -overdraft) {
            return false;
        }
        balance -= amount;
        return true;
    }
}
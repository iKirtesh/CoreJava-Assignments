package Day_08.bank.core;

public class CurrentAccount extends BankAccount {
    private double overdraftLimit;

    public CurrentAccount(int accNo, double balance, String name, String phone, double overdraftLimit) {
        super(accNo, balance, name, phone);
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public boolean withdraw(double amount) {
        if (amount > 0 && (balance - amount) >= -overdraftLimit) {
            balance -= amount;
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return super.toString() + String.format(", Type: Current, Overdraft Limit: %.2f", overdraftLimit);
    }
}

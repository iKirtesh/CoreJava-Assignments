package Day_08.bank.core;

public class SavingAccount extends BankAccount {
    private double interestRate;
    private static final double MIN_BALANCE = 1000.0;

    public SavingAccount(int accNo, double balance, String name, String phone, double interestRate) {
        super(accNo, balance, name, phone);
        this.interestRate = interestRate;
    }

    @Override
    public boolean withdraw(double amount) {
        if (amount > 0 && (balance - amount) >= MIN_BALANCE) {
            balance -= amount;
            return true;
        }
        return false;
    }

    public void applyInterest() {
        balance += balance * (interestRate / 100);
    }

    @Override
    public String toString() {
        return super.toString() + String.format(", Type: Savings, Interest Rate: %.2f%%", interestRate);
    }
}

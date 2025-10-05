
package Day_04.com.bank.core;

public class SavingAccount extends BankAccount {
    private double interestRate;
    private static final double MINIMUM_BALANCE = 1000; // Minimum balance required for savings account
    
    public SavingAccount(int accountNumber, double balance, String customerName, String phoneNumber, double interestRate) {
        super(accountNumber, balance, customerName, phoneNumber);
        this.interestRate = interestRate;
    }
    
    // Apply interest to the account balance
    public void applyInterest() {
        double interest = getBalance() * (interestRate / 100);
        setBalance(getBalance() + interest);
        System.out.printf("Interest of %.2f applied. New balance: %.2f%n", interest, getBalance());
    }
    
    // Override withdraw to prevent negative balance
    @Override
    public boolean withdraw(double amount) {
        if (getBalance() - amount >= MINIMUM_BALANCE) {
            return super.withdraw(amount);
        } else {
            System.out.println("Withdrawal failed. Minimum balance of " + MINIMUM_BALANCE + " must be maintained.");
            return false;
        }
    }
    
    public double getInterestRate() {
        return interestRate;
    }
    
    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }
    
    @Override
    public String toString() {
        return String.format(
            "SavingsAccount[%s, InterestRate=%.2f%%]", 
            super.toString(), interestRate
        );
    }
    
    @Override
    public String getAccountSummary() {
        return super.getAccountSummary() + String.format("%nAccount Type: Savings%nInterest Rate: %.2f%%", interestRate);
    }
}

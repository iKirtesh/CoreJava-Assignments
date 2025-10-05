
package Day_04.com.bank.core;

public class CurrentAccount extends BankAccount {
    private double overdraftLimit;
    
    public CurrentAccount(int accountNumber, double balance, String customerName, String phoneNumber, double overdraftLimit) {
        super(accountNumber, balance, customerName, phoneNumber);
        this.overdraftLimit = overdraftLimit;
    }
    
    // Method to use overdraft facility
    public boolean useOverdraftFacility(double amount) {
        if (amount <= 0) {
            System.out.println("Amount must be positive");
            return false;
        }
        
        double availableFunds = getBalance() + overdraftLimit;
        if (amount <= availableFunds) {
            // Calculate how much of the amount is from overdraft
            double overdraftUsed = Math.max(0, amount - getBalance());
            setBalance(getBalance() - amount);
            overdraftLimit -= overdraftUsed;
            
            System.out.printf("Withdrawn: %.2f (Overdraft used: %.2f)%n", amount, overdraftUsed);
            System.out.printf("Remaining balance: %.2f, Remaining overdraft: %.2f%n", 
                            getBalance(), overdraftLimit);
            return true;
        } else {
            System.out.println("Overdraft limit exceeded. Available: " + availableFunds);
            return false;
        }
    }
    
    // Override withdraw to allow overdraft
    @Override
    public boolean withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be positive");
            return false;
        }
        
        if (getBalance() >= amount) {
            // Sufficient balance, normal withdrawal
            return super.withdraw(amount);
        } else {
            // Use overdraft facility
            return useOverdraftFacility(amount);
        }
    }
    
    public double getOverdraftLimit() {
        return overdraftLimit;
    }
    
    public void setOverdraftLimit(double overdraftLimit) {
        this.overdraftLimit = overdraftLimit;
    }
    
    @Override
    public String toString() {
        return String.format(
            "CurrentAccount[%s, OverdraftLimit=%.2f]", 
            super.toString(), overdraftLimit
        );
    }
    
    @Override
    public String getAccountSummary() {
        return super.getAccountSummary() + 
               String.format("%nAccount Type: Current%nOverdraft Limit: %.2f", overdraftLimit);
    }
}

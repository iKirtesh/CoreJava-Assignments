
package Day_04.com.bank.core;

public class BankAccount {
    private int accountNumber;
    private double balance;
    private String customerName;
    private String phoneNumber;
    
    public BankAccount(int accountNumber, double balance, String customerName, String phoneNumber) {
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.customerName = customerName;
        this.phoneNumber = phoneNumber;
    }
    
    // Getters and Setters
    public int getAccountNumber() {
        return accountNumber;
    }
    
    public double getBalance() {
        return balance;
    }
    
    protected void setBalance(double balance) {
        this.balance = balance;
    }
    
    public String getCustomerName() {
        return customerName;
    }
    
    public String getPhoneNumber() {
        return phoneNumber;
    }
    
    // Methods
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: " + amount + ". New balance: " + balance);
        } else {
            System.out.println("Deposit amount must be positive");
        }
    }
    
    public boolean withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be positive");
            return false;
        }
        if (balance >= amount) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount + ". Remaining balance: " + balance);
            return true;
        }
        System.out.println("Insufficient balance for withdrawal");
        return false;
    }
    
    public String getAccountSummary() {
        return String.format(
            "Account Number: %d%n" +
            "Customer Name: %s%n" +
            "Phone Number: %s%n" +
            "Current Balance: %.2f",
            accountNumber, customerName, phoneNumber, balance
        );
    }
    
    @Override
    public String toString() {
        return String.format(
            "Account[Number=%d, Name=%s, Phone=%s, Balance=%.2f]",
            accountNumber, customerName, phoneNumber, balance
        );
    }
}

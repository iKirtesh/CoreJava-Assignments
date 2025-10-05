package Day_12.bankingapp.core;

public class BankAccount {
    private int accountNo;
    private String customerName;
    private String phoneNumber;
    private double balance;
    private AccountType accountType;

    public BankAccount(int accountNo, String customerName, String phoneNumber, double balance, AccountType accountType) {
        this.accountNo = accountNo;
        this.customerName = customerName;
        this.phoneNumber = phoneNumber;
        this.balance = balance;
        this.accountType = accountType;
    }

    // Getters & Setters
    public int getAccountNo() { return accountNo; }
    public String getCustomerName() { return customerName; }
    public String getPhoneNumber() { return phoneNumber; }
    public double getBalance() { return balance; }
    public void setBalance(double balance) { this.balance = balance; }
    public AccountType getAccountType() { return accountType; }

    @Override
    public String toString() {
        return "BankAccount [accNo=" + accountNo + ", name=" + customerName + ", phone=" + phoneNumber +
                ", balance=" + balance + ", type=" + accountType + "]";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof BankAccount)) return false;
        BankAccount other = (BankAccount) obj;
        return this.accountNo == other.accountNo; // Duplicate based on accNo
    }
}

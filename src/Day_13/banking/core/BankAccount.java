package Day_13.banking.core;

import java.time.LocalDate;

public class BankAccount implements Comparable<BankAccount> {
    private int accountNo;
    private String customerName;
    private String phoneNumber;
    private double balance;
    private AccountType accountType;
    private LocalDate dob;

    public BankAccount(int accountNo, String customerName, String phoneNumber,
                      double balance, AccountType accountType, LocalDate dob) {
        this.accountNo = accountNo;
        this.customerName = customerName;
        this.phoneNumber = phoneNumber;
        this.balance = balance;
        this.accountType = accountType;
        this.dob = dob;
    }

    // Getters & Setters
    public int getAccountNo() { return accountNo; }
    public String getCustomerName() { return customerName; }
    public String getPhoneNumber() { return phoneNumber; }
    public double getBalance() { return balance; }
    public AccountType getAccountType() { return accountType; }
    public LocalDate getDob() { return dob; }

    public void deposit(double amount) {
        balance += amount;
    }

    public void withdraw(double amount) {
        balance -= amount;
    }

    @Override
    public String toString() {
        return "BankAccount [accountNo=" + accountNo + ", name=" + customerName +
               ", phone=" + phoneNumber + ", balance=" + balance +
               ", type=" + accountType + ", dob=" + dob + "]";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof BankAccount)) return false;
        BankAccount other = (BankAccount) obj;
        return this.accountNo == other.accountNo;
    }

    // Natural ordering: by account number
    @Override
    public int compareTo(BankAccount o) {
        return Integer.compare(this.accountNo, o.accountNo);
    }
}

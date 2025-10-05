package Day_09.bank.core;

public class BankAccount {
    private int accountNumber;
    protected double balance;
    private String customerName;
    private String phoneNumber;

    public BankAccount(int accountNumber, double balance, String customerName, String phoneNumber) {
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.customerName = customerName;
        this.phoneNumber = phoneNumber;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getAccountSummary() {
        return "Account Number: " + accountNumber +
               "\nCustomer Name: " + customerName +
               "\nPhone Number: " + phoneNumber +
               "\nBalance: " + balance;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof BankAccount)) return false;
        BankAccount other = (BankAccount) obj;
        return this.accountNumber == other.accountNumber;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(accountNumber);
    }
}

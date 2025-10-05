package Day_11.banking;

public class BankAccount {
    private int accountNo;
    private String customerName;
    private double balance;
    private AccountType accountType;

    public BankAccount(int accountNo, String customerName, double balance, AccountType accountType) {
        this.accountNo = accountNo;
        this.customerName = customerName;
        this.balance = balance;
        this.accountType = accountType;
    }

    // Getters
    public int getAccountNo() { return accountNo; }
    public String getCustomerName() { return customerName; }
    public double getBalance() { return balance; }
    public AccountType getAccountType() { return accountType; }

    @Override
    public String toString() {
        return "BankAccount [accountNo=" + accountNo + ", name=" + customerName +
               ", balance=" + balance + ", type=" + accountType + "]";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof BankAccount)) return false;
        BankAccount other = (BankAccount) obj;
        return this.accountNo == other.accountNo; // duplicate check based on accNo
    }
}

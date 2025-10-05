package Day_08.bank.core;

public abstract class BankAccount {
    protected int accNo;
    protected double balance;
    protected String name;
    protected String phone;

    public BankAccount(int accNo, double balance, String name, String phone) {
        this.accNo = accNo;
        this.balance = balance;
        this.name = name;
        this.phone = phone;
    }

    // Getters and setters
    public int getAccNo() { return accNo; }
    public double getBalance() { return balance; }
    public String getName() { return name; }
    public String getPhone() { return phone; }

    // Business methods
    public abstract boolean withdraw(double amount);
    
    public boolean deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            return true;
        }
        return false;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        BankAccount that = (BankAccount) obj;
        return this.accNo == that.accNo;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(accNo);
    }

    @Override
    public String toString() {
        return String.format("Account[%d] %s - Balance: %.2f, Phone: %s", 
                           accNo, name, balance, phone);
    }
}

package Day_09.bank.core;

public class CurrentAccount extends BankAccount {
    private double overdraftLimit;

    public CurrentAccount(int accountNumber, double balance, String customerName, String phoneNumber, double overdraftLimit) {
        super(accountNumber, balance, customerName, phoneNumber);
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public String getAccountSummary() {
        return super.getAccountSummary() + 
               "\nAccount Type: Current" +
               "\nOverdraft Limit: " + overdraftLimit;
    }
}

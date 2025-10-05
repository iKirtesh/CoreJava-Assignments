package Day_09.bank.core;

public class SavingAccount extends BankAccount {
    private double interestRate;

    public SavingAccount(int accountNumber, double balance, String customerName, String phoneNumber, double interestRate) {
        super(accountNumber, balance, customerName, phoneNumber);
        this.interestRate = interestRate;
    }

    @Override
    public String getAccountSummary() {
        return super.getAccountSummary() + 
               "\nAccount Type: Savings" +
               "\nInterest Rate: " + interestRate + "%";
    }
}

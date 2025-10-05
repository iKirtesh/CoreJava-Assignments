package BankProject.com.Bank.core;


import BankProject.com.exceptions.NegativeBalanceException;

import static BankProject.com.Bank.validations.BankValidations.CheckBal;

public class SavingAccount extends BankAccount {
    private double interestRate;

    public SavingAccount(int accNo, double bal, String name, String mobNum, double interestRate) {
        super(accNo, bal, name, mobNum, AccountType.SAVING);
        this.interestRate = interestRate;
    }

    public void applyInterest() {
        double tempBal = super.getBal();
        tempBal = tempBal + tempBal * (interestRate / 10);
        super.setBal(tempBal);
    }

    @Override
    public void withdraw(double amount) throws NegativeBalanceException {
        double savBal = super.getBal();
        CheckBal(savBal);
        if (savBal >= amount) {
            System.out.println("Amount has been withdrawn " + amount);
            super.setBal(savBal - amount);
        } else {
            System.out.println("Insufficient balance");
        }
    }

    @Override
    public String toString() {
        return super.toString() + " Interest Rate " + interestRate;
    }
}

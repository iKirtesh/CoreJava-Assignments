package BankProject.com.Bank.service;

import static BankProject.com.Bank.validations.BankValidations.validateCurrentAccount;
import static BankProject.com.Bank.validations.BankValidations.validateSavingAccount;

import java.util.HashMap;
import java.util.Map;

import BankProject.com.Bank.core.BankAccount;
import BankProject.com.exceptions.EqualAccountNumberException;
import BankProject.com.exceptions.NegativeBalanceException;



public class BankServiceImpl implements BankService {
    private Map<Integer, BankAccount> Bank = new HashMap<>();

    // Open saving account
    @Override
    public String openSavingAccount(int accNo, double bal, String name, String mobNum, double interestRate)
            throws EqualAccountNumberException {
        BankAccount ref = validateSavingAccount(accNo, bal, name, mobNum, interestRate, Bank);
        Bank.put(accNo, ref);
        return "Your Saving account is created!!!";
    }

    // Open current account
    @Override
    public String openCurrentAccount(int accNo, double bal, String name, String mobNum, double overDraftLimit)
            throws EqualAccountNumberException {
        BankAccount ref = validateCurrentAccount(accNo, bal, name, mobNum, overDraftLimit, Bank);
        Bank.put(accNo, ref);
        return "Your Current account is created!!!";
    }

    // Withdraw method
    @Override
    public void withdraw(int accNo, double amount) throws NegativeBalanceException {
        if (Bank.containsKey(accNo)) {
            Bank.get(accNo).withdraw(amount);
        } else {
            System.out.println("Account not found!");
        }
    }

    // Deposit method
    @Override
    public void deposit(int accNo, double amount) throws NegativeBalanceException {
        if (Bank.containsKey(accNo)) {
            Bank.get(accNo).deposit(amount);
        } else {
            System.out.println("Account not found!");
        }
    }

    // Display method
    @Override
    public void displayCustomerDetails() {
        if (Bank.isEmpty()) {
            System.out.println("No accounts found!");
        } else {
            Bank.values().forEach(System.out::println);
        }
    }
}

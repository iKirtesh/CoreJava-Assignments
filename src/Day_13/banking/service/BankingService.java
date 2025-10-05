package Day_13.banking.service;

import Day_13.banking.custom_exceptions.BankingException;
import Day_13.banking.core.AccountType;

public interface BankingService {
    void openSavingAccount(int accNo, String name, String phone, double balance, String dob) throws BankingException;
    void openCurrentAccount(int accNo, String name, String phone, double balance, String dob) throws BankingException;
    void deposit(int accNo, double amount) throws BankingException;
    void withdraw(int accNo, double amount) throws BankingException;
    void transferFunds(int srcAccNo, int destAccNo, double amount) throws BankingException;
    void closeAccount(int accNo) throws BankingException;
    void applyInterest(double rate);
    void displayPhoneNumbers(AccountType type, double minBalance);
    void displayAccountsSortedByAccNo();
    void displayAccountsSortedByTypeAndBalance();
    void displayAccountsSortedByDobAndBalance();
    void deleteAccountsBelowBalance(double minBalance);
    void deleteAllCurrentAccounts();
    void displayAccounts();
}

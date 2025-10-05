package Day_12.bankingapp.service;

import Day_12.bankingapp.core.AccountType;
import Day_12.bankingapp.exceptions.BankingException;

public interface BankingService {
    void openSavingAccount(int accNo, String name, String phone, double balance) throws BankingException;
    void openCurrentAccount(int accNo, String name, String phone, double balance) throws BankingException;
    void withdraw(int accNo, double amount) throws BankingException;
    void deposit(int accNo, double amount) throws BankingException;
    void transferFunds(int srcAcc, int destAcc, double amount) throws BankingException;
    void closeAccount(int accNo) throws BankingException;
    void applyInterestToSavingAccounts();
    void displayPhonesByTypeAndBalance(AccountType type, double minBalance);
    void displaySortedAccounts();
    void deleteAllCurrentAccounts();
    void displayAllAccounts();
}

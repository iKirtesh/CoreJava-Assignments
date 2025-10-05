package Day_12.bankingapp.service;

import Day_12.bankingapp.core.*;
import Day_12.bankingapp.exceptions.BankingException;
import Day_12.bankingapp.validations.BankingValidations;

import java.util.*;

public class BankingServiceImpl implements BankingService {
    private List<BankAccount> accounts;

    public BankingServiceImpl() {
        accounts = new ArrayList<>();
    }

    @Override
    public void openSavingAccount(int accNo, String name, String phone, double balance) throws BankingException {
        BankAccount acc = new BankAccount(accNo, name, phone, balance, AccountType.SAVING);
        BankingValidations.validateNewAccount(accounts, acc);
        accounts.add(acc);
        System.out.println("Saving account opened: " + acc);
    }

    @Override
    public void openCurrentAccount(int accNo, String name, String phone, double balance) throws BankingException {
        BankAccount acc = new BankAccount(accNo, name, phone, balance, AccountType.CURRENT);
        BankingValidations.validateNewAccount(accounts, acc);
        accounts.add(acc);
        System.out.println("Current account opened: " + acc);
    }

    @Override
    public void withdraw(int accNo, double amount) throws BankingException {
        BankAccount acc = BankingValidations.findAccountByNo(accounts, accNo);
        if (acc.getBalance() < amount) throw new BankingException("Insufficient Balance!");
        acc.setBalance(acc.getBalance() - amount);
        System.out.println("Withdrawn " + amount + " from account " + accNo);
    }

    @Override
    public void deposit(int accNo, double amount) throws BankingException {
        BankAccount acc = BankingValidations.findAccountByNo(accounts, accNo);
        acc.setBalance(acc.getBalance() + amount);
        System.out.println("Deposited " + amount + " to account " + accNo);
    }

    @Override
    public void transferFunds(int srcAcc, int destAcc, double amount) throws BankingException {
        BankAccount src = BankingValidations.findAccountByNo(accounts, srcAcc);
        BankAccount dest = BankingValidations.findAccountByNo(accounts, destAcc);
        if (src.getBalance() < amount) throw new BankingException("Insufficient balance in source account!");
        src.setBalance(src.getBalance() - amount);
        dest.setBalance(dest.getBalance() + amount);
        System.out.println("Transferred " + amount + " from " + srcAcc + " to " + destAcc);
    }

    @Override
    public void closeAccount(int accNo) throws BankingException {
        BankAccount acc = BankingValidations.findAccountByNo(accounts, accNo);
        accounts.remove(acc);
        System.out.println("Closed account " + accNo);
    }

    @Override
    public void applyInterestToSavingAccounts() {
        for (BankAccount acc : accounts) {
            if (acc.getAccountType() == AccountType.SAVING) {
                double interest = acc.getBalance() * BankingValidations.INTEREST_RATE;
                acc.setBalance(acc.getBalance() + interest);
            }
        }
        System.out.println("Interest applied to all saving accounts.");
    }

    @Override
    public void displayPhonesByTypeAndBalance(AccountType type, double minBalance) {
        System.out.println("Phone numbers for " + type + " accounts with balance > " + minBalance + ":");
        accounts.stream()
                .filter(a -> a.getAccountType() == type && a.getBalance() > minBalance)
                .forEach(a -> System.out.println("Phone: " + a.getPhoneNumber() + " (AccNo: " + a.getAccountNo() + ")"));
    }

    @Override
    public void displaySortedAccounts() {
        System.out.println("Accounts sorted by account number:");
        accounts.stream()
                .sorted(Comparator.comparingInt(BankAccount::getAccountNo))
                .forEach(System.out::println);
    }

    @Override
    public void deleteAllCurrentAccounts() {
        accounts.removeIf(a -> a.getAccountType() == AccountType.CURRENT);
        System.out.println("All current accounts deleted.");
    }

    @Override
    public void displayAllAccounts() {
        System.out.println("\nAll Accounts:");
        accounts.forEach(System.out::println);
    }
}

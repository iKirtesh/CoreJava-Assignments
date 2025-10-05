package Day_13.banking.service;

import java.time.LocalDate;
import java.util.*;
import Day_13.banking.core.*;
import Day_13.banking.utils.BankingValidations;
import Day_13.banking.custom_exceptions.BankingException;

public class BankingServiceImpl implements BankingService {
    private List<BankAccount> accounts;

    public BankingServiceImpl() {
        accounts = new ArrayList<>();
    }

    private BankAccount findAccount(int accNo) throws BankingException {
        return accounts.stream()
                .filter(a -> a.getAccountNo() == accNo)
                .findFirst()
                .orElseThrow(() -> new BankingException("Account not found: " + accNo));
    }

    @Override
    public void openSavingAccount(int accNo, String name, String phone, double balance, String dob) throws BankingException {
        BankAccount newAcc = new BankAccount(accNo, name, phone, balance, AccountType.SAVING, LocalDate.parse(dob));
        BankingValidations.validate(accounts, newAcc);
        accounts.add(newAcc);
        System.out.println("Saving Account Opened: " + newAcc);
    }

    @Override
    public void openCurrentAccount(int accNo, String name, String phone, double balance, String dob) throws BankingException {
        BankAccount newAcc = new BankAccount(accNo, name, phone, balance, AccountType.CURRENT, LocalDate.parse(dob));
        BankingValidations.validate(accounts, newAcc);
        accounts.add(newAcc);
        System.out.println("Current Account Opened: " + newAcc);
    }

    @Override
    public void deposit(int accNo, double amount) throws BankingException {
        BankAccount acc = findAccount(accNo);
        acc.deposit(amount);
        System.out.println("Deposited " + amount + " to " + accNo);
    }

    @Override
    public void withdraw(int accNo, double amount) throws BankingException {
        BankAccount acc = findAccount(accNo);
        if (acc.getBalance() < amount)
            throw new BankingException("Insufficient balance!");
        acc.withdraw(amount);
        System.out.println("Withdrew " + amount + " from " + accNo);
    }

    @Override
    public void transferFunds(int srcAccNo, int destAccNo, double amount) throws BankingException {
        BankAccount src = findAccount(srcAccNo);
        BankAccount dest = findAccount(destAccNo);
        if (src.getBalance() < amount)
            throw new BankingException("Insufficient balance in source account!");
        src.withdraw(amount);
        dest.deposit(amount);
        System.out.println("Transferred " + amount + " from " + srcAccNo + " to " + destAccNo);
    }

    @Override
    public void closeAccount(int accNo) throws BankingException {
        BankAccount acc = findAccount(accNo);
        accounts.remove(acc);
        System.out.println("Account closed: " + accNo);
    }

    @Override
    public void applyInterest(double rate) {
        accounts.stream()
                .filter(a -> a.getAccountType() == AccountType.SAVING)
                .forEach(a -> a.deposit(a.getBalance() * rate / 100));
        System.out.println("Interest applied to all saving accounts.");
    }

    @Override
    public void displayPhoneNumbers(AccountType type, double minBalance) {
        System.out.println("Phone numbers for " + type + " accounts with balance > " + minBalance + ":");
        accounts.stream()
                .filter(a -> a.getAccountType() == type && a.getBalance() > minBalance)
                .forEach(a -> System.out.println(a.getCustomerName() + " -> " + a.getPhoneNumber()));
    }

    @Override
    public void displayAccountsSortedByAccNo() {
        System.out.println("\nAccounts sorted by account number (Natural Ordering):");
        accounts.stream()
                .sorted()
                .forEach(System.out::println);
    }

    @Override
    public void displayAccountsSortedByTypeAndBalance() {
        System.out.println("\nAccounts sorted by type and balance (Custom Ordering):");
        accounts.stream()
                .sorted(new Comparator<BankAccount>() {
                    public int compare(BankAccount a1, BankAccount a2) {
                        int typeCompare = a1.getAccountType().compareTo(a2.getAccountType());
                        if (typeCompare != 0) return typeCompare;
                        return Double.compare(a1.getBalance(), a2.getBalance());
                    }
                })
                .forEach(System.out::println);
    }

    @Override
    public void displayAccountsSortedByDobAndBalance() {
        System.out.println("\nAccounts sorted by date of birth and balance (Custom Ordering):");
        accounts.stream()
                .sorted(new Comparator<BankAccount>() {
                    public int compare(BankAccount a1, BankAccount a2) {
                        int dobCompare = a1.getDob().compareTo(a2.getDob());
                        if (dobCompare != 0) return dobCompare;
                        return Double.compare(a1.getBalance(), a2.getBalance());
                    }
                })
                .forEach(System.out::println);
    }

    @Override
    public void deleteAccountsBelowBalance(double minBalance) {
        int count = (int) accounts.stream()
                .filter(a -> a.getBalance() < minBalance)
                .count();
        accounts.removeIf(a -> a.getBalance() < minBalance);
        System.out.println("Deleted " + count + " accounts with balance < " + minBalance);
    }

    @Override
    public void deleteAllCurrentAccounts() {
        int count = (int) accounts.stream()
                .filter(a -> a.getAccountType() == AccountType.CURRENT)
                .count();
        accounts.removeIf(a -> a.getAccountType() == AccountType.CURRENT);
        System.out.println("Deleted " + count + " current accounts.");
    }

    @Override
    public void displayAccounts() {
        System.out.println("\nAll Accounts (" + accounts.size() + "):");
        accounts.forEach(System.out::println);
    }
}

package Day_08.bank;

import java.util.Scanner;
import Day_08.bank.core.*;
import Day_08.bank.exception.DuplicateAccountException;
import Day_08.bank.validation.AccountValidator;

public class BankingApp {
    private static final int MAX_ACCOUNTS = 100;
    private static BankAccount[] accounts = new BankAccount[MAX_ACCOUNTS];
    private static int accountCount = 0;
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean exit = false;
        
        while (!exit) {
            System.out.println("\n===== Banking System =====");
            System.out.println("1. Open Savings Account");
            System.out.println("2. Open Current Account");
            System.out.println("3. Display All Accounts");
            System.out.println("4. Deposit Money");
            System.out.println("5. Withdraw Money");
            System.out.println("6. Apply Interest (Savings)");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline
            
            try {
                switch (choice) {
                    case 1:
                        openSavingsAccount();
                        break;
                    case 2:
                        openCurrentAccount();
                        break;
                    case 3:
                        displayAllAccounts();
                        break;
                    case 4:
                        performDeposit();
                        break;
                    case 5:
                        performWithdrawal();
                        break;
                    case 6:
                        applyInterest();
                        break;
                    case 0:
                        exit = true;
                        System.out.println("Thank you for using our banking system!");
                        break;
                    default:
                        System.out.println("Invalid choice. Please try again.");
                }
            } catch (DuplicateAccountException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("An error occurred: " + e.getMessage());
                scanner.nextLine(); // Clear the buffer
            }
        }
        
        scanner.close();
    }

    private static void openSavingsAccount() throws DuplicateAccountException {
        if (accountCount >= MAX_ACCOUNTS) {
            System.out.println("Maximum number of accounts reached!");
            return;
        }
        
        System.out.println("\n--- Open Savings Account ---");
        System.out.print("Enter account number: ");
        int accNo = scanner.nextInt();
        
        System.out.print("Enter initial balance: ");
        double balance = scanner.nextDouble();
        
        System.out.print("Enter name: ");
        scanner.nextLine(); // Consume newline
        String name = scanner.nextLine();
        
        System.out.print("Enter phone: ");
        String phone = scanner.nextLine();
        
        System.out.print("Enter interest rate (%): ");
        double rate = scanner.nextDouble();
        
        SavingAccount newAccount = new SavingAccount(accNo, balance, name, phone, rate);
        
        // Validate for duplicate account number
        AccountValidator.validateAccountNumber(accounts, newAccount);
        
        accounts[accountCount++] = newAccount;
        System.out.println("Savings account opened successfully!");
    }

    private static void openCurrentAccount() throws DuplicateAccountException {
        if (accountCount >= MAX_ACCOUNTS) {
            System.out.println("Maximum number of accounts reached!");
            return;
        }
        
        System.out.println("\n--- Open Current Account ---");
        System.out.print("Enter account number: ");
        int accNo = scanner.nextInt();
        
        System.out.print("Enter initial balance: ");
        double balance = scanner.nextDouble();
        
        System.out.print("Enter name: ");
        scanner.nextLine(); // Consume newline
        String name = scanner.nextLine();
        
        System.out.print("Enter phone: ");
        String phone = scanner.nextLine();
        
        System.out.print("Enter overdraft limit: ");
        double limit = scanner.nextDouble();
        
        CurrentAccount newAccount = new CurrentAccount(accNo, balance, name, phone, limit);
        
        // Validate for duplicate account number
        AccountValidator.validateAccountNumber(accounts, newAccount);
        
        accounts[accountCount++] = newAccount;
        System.out.println("Current account opened successfully!");
    }

    private static void displayAllAccounts() {
        if (accountCount == 0) {
            System.out.println("No accounts found!");
            return;
        }
        
        System.out.println("\n--- All Accounts ---");
        for (int i = 0; i < accountCount; i++) {
            System.out.println(accounts[i]);
        }
    }

    private static BankAccount findAccount(int accNo) {
        for (int i = 0; i < accountCount; i++) {
            if (accounts[i].getAccNo() == accNo) {
                return accounts[i];
            }
        }
        return null;
    }

    private static void performDeposit() {
        System.out.print("\nEnter account number: ");
        int accNo = scanner.nextInt();
        
        BankAccount account = findAccount(accNo);
        if (account == null) {
            System.out.println("Account not found!");
            return;
        }
        
        System.out.print("Enter amount to deposit: ");
        double amount = scanner.nextDouble();
        
        if (account.deposit(amount)) {
            System.out.println("Deposit successful! New balance: " + account.getBalance());
        } else {
            System.out.println("Invalid deposit amount!");
        }
    }

    private static void performWithdrawal() {
        System.out.print("\nEnter account number: ");
        int accNo = scanner.nextInt();
        
        BankAccount account = findAccount(accNo);
        if (account == null) {
            System.out.println("Account not found!");
            return;
        }
        
        System.out.print("Enter amount to withdraw: ");
        double amount = scanner.nextDouble();
        
        if (account.withdraw(amount)) {
            System.out.println("Withdrawal successful! New balance: " + account.getBalance());
        } else {
            System.out.println("Withdrawal failed! Insufficient funds or invalid amount.");
        }
    }

    private static void applyInterest() {
        System.out.print("\nEnter savings account number: ");
        int accNo = scanner.nextInt();
        
        BankAccount account = findAccount(accNo);
        if (account == null) {
            System.out.println("Account not found!");
            return;
        }
        
        if (account instanceof SavingAccount) {
            ((SavingAccount) account).applyInterest();
            System.out.println("Interest applied! New balance: " + account.getBalance());
        } else {
            System.out.println("This is not a savings account!");
        }
    }
}

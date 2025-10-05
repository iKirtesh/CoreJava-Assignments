package Day_04.com.tester;
import Day_04.com.bank.core.BankAccount;
import Day_04.com.bank.core.CurrentAccount;
import Day_04.com.bank.core.SavingAccount;

import java.util.Scanner;

public class BankTester {
    private static final int MAX_ACCOUNTS = 100;
    private static BankAccount[] accounts = new BankAccount[MAX_ACCOUNTS];
    private static int accountCount = 0;
    private static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        boolean exit = false;
        
        while (!exit) {
            System.out.println("\n===== Banking System Menu =====");
            System.out.println("1. Create Savings Account");
            System.out.println("2. Create Current Account");
            System.out.println("3. Display All Accounts");
            System.out.println("4. Deposit Money");
            System.out.println("5. Withdraw Money");
            System.out.println("6. Apply Interest (Savings Account)");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");
            
            int choice = scanner.nextInt();
            
            switch (choice) {
                case 1:
                    createSavingsAccount();
                    break;
                case 2:
                    createCurrentAccount();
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
                case 7:
                    exit = true;
                    System.out.println("Thank you for using our banking system!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
        
        scanner.close();
    }
    
    private static void createSavingsAccount() {
        if (accountCount >= MAX_ACCOUNTS) {
            System.out.println("Maximum number of accounts reached!");
            return;
        }
        
        System.out.println("\n--- Create Savings Account ---");
        System.out.print("Enter account number: ");
        int accNo = scanner.nextInt();
        
        System.out.print("Enter initial balance: ");
        double balance = scanner.nextDouble();
        
        System.out.print("Enter customer name: ");
        String name = scanner.next();
        
        System.out.print("Enter phone number: ");
        String phone = scanner.next();
        
        System.out.print("Enter interest rate (%): ");
        double rate = scanner.nextDouble();
        
        accounts[accountCount++] = new SavingAccount(accNo, balance, name, phone, rate);
        System.out.println("Savings account created successfully!");
    }
    
    private static void createCurrentAccount() {
        if (accountCount >= MAX_ACCOUNTS) {
            System.out.println("Maximum number of accounts reached!");
            return;
        }
        
        System.out.println("\n--- Create Current Account ---");
        System.out.print("Enter account number: ");
        int accNo = scanner.nextInt();
        
        System.out.print("Enter initial balance: ");
        double balance = scanner.nextDouble();
        
        System.out.print("Enter customer name: ");
        String name = scanner.next();
        
        System.out.print("Enter phone number: ");
        String phone = scanner.next();
        
        System.out.print("Enter overdraft limit: ");
        double limit = scanner.nextDouble();
        
        accounts[accountCount++] = new CurrentAccount(accNo, balance, name, phone, limit);
        System.out.println("Current account created successfully!");
    }
    
    private static void displayAllAccounts() {
        if (accountCount == 0) {
            System.out.println("No accounts found!");
            return;
        }
        
        System.out.println("\n--- All Accounts ---");
        for (int i = 0; i < accountCount; i++) {
            System.out.println("\n" + accounts[i].getAccountSummary());
            System.out.println("------------------------");
        }
    }
    
    private static BankAccount findAccount(int accountNumber) {
        for (int i = 0; i < accountCount; i++) {
            if (accounts[i].getAccountNumber() == accountNumber) {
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
        
        account.deposit(amount);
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
        
        account.withdraw(amount);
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
        } else {
            System.out.println("This is not a savings account!");
        }
    }
}

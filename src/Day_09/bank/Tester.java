package Day_09.bank;

import Day_09.bank.core.*;
import Day_09.bank.exception.BankException;
import Day_09.bank.validation.BankValidation;
import java.util.List;
import java.util.Scanner;

public class Tester {
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int choice = 0;
        
        do {
            System.out.println("\n--- Banking System Menu ---");
            System.out.println("1. Open Savings Account");
            System.out.println("2. Open Current Account");
            System.out.println("3. View All Accounts");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            
            try {
                choice = Integer.parseInt(scanner.nextLine());
                
                switch (choice) {
                    case 1:
                        openSavingsAccount();
                        break;
                    case 2:
                        openCurrentAccount();
                        break;
                    case 3:
                        viewAllAccounts();
                        break;
                    case 4:
                        System.out.println("Thank you for using our banking system!");
                        break;
                    default:
                        System.out.println("Invalid choice. Please try again.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number!");
                choice = 0;
            } catch (BankException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("An unexpected error occurred: " + e.getMessage());
            }
            
        } while (choice != 4);
        
        scanner.close();
    }
    
    private static void openSavingsAccount() throws BankException {
        System.out.println("\n--- Open Savings Account ---");
        
        System.out.print("Enter Account Number: ");
        int accNumber = Integer.parseInt(scanner.nextLine());
        
        System.out.print("Enter Initial Balance: ");
        double balance = Double.parseDouble(scanner.nextLine());
        
        System.out.print("Enter Customer Name: ");
        String name = scanner.nextLine();
        
        System.out.print("Enter Phone Number: ");
        String phone = scanner.nextLine();
        
        System.out.print("Enter Interest Rate (%): ");
        double rate = Double.parseDouble(scanner.nextLine());
        
        SavingAccount account = new SavingAccount(accNumber, balance, name, phone, rate);
        BankValidation.validateNewAccount(account);
        
        System.out.println("\nSavings Account created successfully!");
        System.out.println(account.getAccountSummary());
    }
    
    private static void openCurrentAccount() throws BankException {
        System.out.println("\n--- Open Current Account ---");
        
        System.out.print("Enter Account Number: ");
        int accNumber = Integer.parseInt(scanner.nextLine());
        
        System.out.print("Enter Initial Balance: ");
        double balance = Double.parseDouble(scanner.nextLine());
        
        System.out.print("Enter Customer Name: ");
        String name = scanner.nextLine();
        
        System.out.print("Enter Phone Number: ");
        String phone = scanner.nextLine();
        
        System.out.print("Enter Overdraft Limit: ");
        double limit = Double.parseDouble(scanner.nextLine());
        
        CurrentAccount account = new CurrentAccount(accNumber, balance, name, phone, limit);
        BankValidation.validateNewAccount(account);
        
        System.out.println("\nCurrent Account created successfully!");
        System.out.println(account.getAccountSummary());
    }
    
    private static void viewAllAccounts() {
        List<BankAccount> accounts = BankValidation.getAllAccounts();
        
        if (accounts.isEmpty()) {
            System.out.println("\nNo accounts found!");
            return;
        }
        
        System.out.println("\n--- All Accounts ---");
        for (int i = 0; i < accounts.size(); i++) {
            System.out.println("\nAccount #" + (i + 1));
            System.out.println(accounts.get(i).getAccountSummary());
            System.out.println("-------------------");
        }
    }
}

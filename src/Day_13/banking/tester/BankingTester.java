package Day_13.banking.tester;

import java.util.Scanner;
import Day_13.banking.service.*;
import Day_13.banking.custom_exceptions.*;
import Day_13.banking.core.*;

public class BankingTester {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            BankingService service = new BankingServiceImpl();
            boolean exit = false;
            
            // Add some sample data
            try {
                service.openSavingAccount(101, "John Doe", "1234567890", 5000, "1990-01-15");
                service.openCurrentAccount(102, "Jane Smith", "9876543210", 10000, "1985-05-20");
                service.openSavingAccount(103, "Alice Johnson", "5551234567", 1500, "1995-11-30");
                service.openCurrentAccount(104, "Bob Brown", "4445556666", 2000, "1980-07-10");
            } catch (BankingException e) {
                System.out.println("Error initializing sample data: " + e.getMessage());
            }
            
            while (!exit) {
                System.out.println("\n===== Banking System Menu =====");
                System.out.println("1. Open Saving Account");
                System.out.println("2. Open Current Account");
                System.out.println("3. Deposit");
                System.out.println("4. Withdraw");
                System.out.println("5. Transfer Funds");
                System.out.println("6. Close Account");
                System.out.println("7. Apply Interest to Saving Accounts");
                System.out.println("8. Display Phone Numbers by Account Type & Min Balance");
                System.out.println("9. Display Accounts Sorted by Account Number");
                System.out.println("10. Display Accounts Sorted by Type & Balance");
                System.out.println("11. Display Accounts Sorted by DOB & Balance");
                System.out.println("12. Delete Accounts Below Specified Balance");
                System.out.println("13. Delete All Current Accounts");
                System.out.println("14. Display All Accounts");
                System.out.println("0. Exit");
                System.out.print("Enter your choice: ");

                try {
                    int choice = sc.nextInt();
                    sc.nextLine(); // Consume newline
                    
                    switch (choice) {
                        case 1:
                            System.out.print("Enter account number: ");
                            int accNo = sc.nextInt();
                            sc.nextLine(); // Consume newline
                            System.out.print("Enter customer name: ");
                            String name = sc.nextLine();
                            System.out.print("Enter phone number: ");
                            String phone = sc.nextLine();
                            System.out.print("Enter initial balance: ");
                            double balance = sc.nextDouble();
                            sc.nextLine(); // Consume newline
                            System.out.print("Enter date of birth (yyyy-mm-dd): ");
                            String dob = sc.nextLine();
                            service.openSavingAccount(accNo, name, phone, balance, dob);
                            break;
                            
                        case 2:
                            System.out.print("Enter account number: ");
                            accNo = sc.nextInt();
                            sc.nextLine(); // Consume newline
                            System.out.print("Enter customer name: ");
                            name = sc.nextLine();
                            System.out.print("Enter phone number: ");
                            phone = sc.nextLine();
                            System.out.print("Enter initial balance: ");
                            balance = sc.nextDouble();
                            sc.nextLine(); // Consume newline
                            System.out.print("Enter date of birth (yyyy-mm-dd): ");
                            dob = sc.nextLine();
                            service.openCurrentAccount(accNo, name, phone, balance, dob);
                            break;
                            
                        case 3:
                            System.out.print("Enter account number: ");
                            accNo = sc.nextInt();
                            System.out.print("Enter amount to deposit: ");
                            double amount = sc.nextDouble();
                            service.deposit(accNo, amount);
                            break;
                            
                        case 4:
                            System.out.print("Enter account number: ");
                            accNo = sc.nextInt();
                            System.out.print("Enter amount to withdraw: ");
                            amount = sc.nextDouble();
                            service.withdraw(accNo, amount);
                            break;
                            
                        case 5:
                            System.out.print("Enter source account number: ");
                            int srcAccNo = sc.nextInt();
                            System.out.print("Enter destination account number: ");
                            int destAccNo = sc.nextInt();
                            System.out.print("Enter amount to transfer: ");
                            amount = sc.nextDouble();
                            service.transferFunds(srcAccNo, destAccNo, amount);
                            break;
                            
                        case 6:
                            System.out.print("Enter account number to close: ");
                            accNo = sc.nextInt();
                            service.closeAccount(accNo);
                            break;
                            
                        case 7:
                            System.out.print("Enter interest rate (e.g., 4.5 for 4.5%): ");
                            double rate = sc.nextDouble();
                            service.applyInterest(rate);
                            break;
                            
                        case 8:
                            System.out.print("Enter account type (SAVING/CURRENT): ");
                            String typeStr = sc.next().toUpperCase();
                            AccountType type = AccountType.valueOf(typeStr);
                            System.out.print("Enter minimum balance: ");
                            double minBalance = sc.nextDouble();
                            service.displayPhoneNumbers(type, minBalance);
                            break;
                            
                        case 9:
                            service.displayAccountsSortedByAccNo();
                            break;
                            
                        case 10:
                            service.displayAccountsSortedByTypeAndBalance();
                            break;
                            
                        case 11:
                            service.displayAccountsSortedByDobAndBalance();
                            break;
                            
                        case 12:
                            System.out.print("Enter minimum balance (accounts below this will be deleted): ");
                            minBalance = sc.nextDouble();
                            service.deleteAccountsBelowBalance(minBalance);
                            break;
                            
                        case 13:
                            service.deleteAllCurrentAccounts();
                            break;
                            
                        case 14:
                            service.displayAccounts();
                            break;
                            
                        case 0:
                            exit = true;
                            System.out.println("Thank you for using the Banking System. Goodbye!");
                            break;
                            
                        default:
                            System.out.println("Invalid choice. Please try again.");
                    }
                } catch (Exception e) {
                    System.out.println("Error: " + e.getMessage());
                    sc.nextLine(); // Clear the buffer in case of input mismatch
                }
            }
        }
    }
}

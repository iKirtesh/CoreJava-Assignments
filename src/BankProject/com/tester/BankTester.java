package BankProject.com.tester;

import BankProject.com.Bank.service.BankService;
import BankProject.com.Bank.service.BankServiceImpl;

import java.util.Scanner;

public class BankTester {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int ch = 0;
            BankService bank = new BankServiceImpl();
            
            do {
                System.out.println(
                    "==========================\n" +
                    "1. Open savings account\n" +
                    "2. Open current account\n" +
                    "3. Display account summary\n" +
                    "4. Deposit\n" +
                    "5. Withdraw\n" +
                    "0. Exit\n" +
                    "==========================");
                System.out.print("Enter your choice: ");
                
                try {
                    ch = sc.nextInt();
                    
                    switch (ch) {
                        case 1:
                            System.out.println("Enter details for new savings account (accNo, bal, name, mobNum, interestRate):");
                            System.out.println("Status: " + bank.openSavingAccount(
                                sc.nextInt(),   // accNo
                                sc.nextDouble(), // bal
                                sc.next(),      // name
                                sc.next(),      // mobNum
                                sc.nextDouble() // interestRate
                            ));
                            break;
                            
                        case 2:
                            System.out.println("Enter details for new current account (accNo, bal, name, mobNum, overDraftLimit):");
                            System.out.println("Status: " + bank.openCurrentAccount(
                                sc.nextInt(),   // accNo
                                sc.nextDouble(), // bal
                                sc.next(),      // name
                                sc.next(),      // mobNum
                                sc.nextDouble() // overDraftLimit
                            ));
                            break;
                            
                        case 3:
                            System.out.println("\n--- Account Summary ---");
                            bank.displayCustomerDetails();
                            System.out.println("----------------------\n");
                            break;
                            
                        case 4:
                            System.out.println("Enter account number and amount to deposit:");
                            bank.deposit(sc.nextInt(), sc.nextDouble());
                            break;
                            
                        case 5:
                            System.out.println("Enter account number and amount to withdraw:");
                            bank.withdraw(sc.nextInt(), sc.nextDouble());
                            break;
                            
                        case 0:
                            System.out.println("Thank you for using our banking services!");
                            break;
                            
                        default:
                            System.out.println("Invalid choice. Please try again.");
                    }
                } catch (Exception e) {
                    System.out.println("Error: " + e.getMessage());
                    sc.nextLine(); // Clear the scanner buffer
                }
                
                System.out.println(); // Add a blank line for better readability
                
            } while (ch != 0);
        }
    }
}

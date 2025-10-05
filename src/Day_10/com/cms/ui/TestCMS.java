package Day_10.com.cms.ui;

import java.util.Scanner;
import Day_10.com.cms.service.CMSService;
import Day_10.com.cms.service.CMSServiceImpl;

public class TestCMS {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Enter max number of customers to service:");
            CMSService service = new CMSServiceImpl(sc.nextInt());
            sc.nextLine(); // Consume newline
            
            boolean exit = false;
            while (!exit) {
                System.out.println("\n--- CMS Menu ---");
                System.out.println("1. Register Customer");
                System.out.println("2. Display All Customers");
                System.out.println("0. Exit");
                System.out.print("Choose an option: ");
                
                try {
                    int choice = sc.nextInt();
                    sc.nextLine(); // Consume newline
                    
                    switch (choice) {
                        case 1:
                            System.out.println("\n--- Register New Customer ---");
                            System.out.println("Enter customer details (space separated):");
                            System.out.print("firstName lastName email password regAmount(YYYY-MM-DD) plan: ");
                            String[] details = sc.nextLine().split(" ");
                            
                            if (details.length < 7) {
                                System.out.println("Insufficient details! Please provide all required information.");
                                break;
                            }
                            
                            // Parse the input
                            String firstName = details[0];
                            String lastName = details[1];
                            String email = details[2];
                            String password = details[3];
                            int regAmount = Integer.parseInt(details[4]);
                            String dob = details[5];
                            String plan = details[6].toUpperCase();
                            
                            // Register the customer
                            String status = service.registerCustomer(
                                firstName, lastName, email, password, 
                                regAmount, dob, plan
                            );
                            System.out.println("Status: " + status);
                            break;
                            
                        case 2:
                            System.out.println("\n--- All Registered Customers ---");
                            service.displayCustomerDetails();
                            break;
                            
                        case 0:
                            exit = true;
                            System.out.println("Thank you for using CMS. Goodbye!");
                            break;
                            
                        default:
                            System.out.println("Invalid choice. Please try again.");
                    }
                } catch (Exception e) {
                    System.out.println("Error: " + e.getMessage());
                    sc.nextLine(); // Clear the buffer
                }
            }
        } catch (Exception e) {
            System.out.println("An error occurred: " + e.getMessage());
            e.printStackTrace();
        }
    }
}

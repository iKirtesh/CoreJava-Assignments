package Day_15.com.cms.ui;

import Day_15.com.cms.core.Customer;
import Day_15.com.cms.service.CMSService;
import Day_15.com.cms.service.CMSServiceImpl;

import java.util.Scanner;

public class TestCMS {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
        CMSService service = new CMSServiceImpl();
            boolean exit = false;
            while (!exit) {
                System.out.println("\n--- Customer Management System ---");
                System.out.println("1. Register Customer");
                System.out.println("2. Display All Customers");
                System.out.println("3. Sign In");
                System.out.println("4. Change Password");
                System.out.println("5. Unsubscribe Customer");
                System.out.println("6. Search By Plan & Date of Birth");
                System.out.println("7. Sort Customers by Email");
                System.out.println("0. Exit");
                System.out.print("Choose an option: ");
                
                try {
                    int choice = sc.nextInt();
                    sc.nextLine(); // Consume newline
                    
                    switch (choice) {
                        case 1:
                            System.out.println("\n--- Register New Customer ---");
                            System.out.println("Enter details (firstName lastName email password amount dob plan):");
                            System.out.println("Plans available: SILVER(1000), GOLD(2000), DIAMOND(5000), PLATINUM(10000)");
                            System.out.println("Date format: yyyy-MM-dd");
                            System.out.println("Example: John Doe john@test.com pass123 2000 1990-01-15 GOLD");
                            
                            System.out.print("Enter details: ");
                            String[] details = sc.nextLine().split("\\s+");
                            if (details.length < 7) {
                                System.out.println("Insufficient details provided!");
                                break;
                            }
                            try {
                                String result = service.registerCustomer(
                                    details[0], // firstName
                                    details[1], // lastName
                                    details[2], // email
                                    details[3], // password
                                    Integer.parseInt(details[4]), // amount
                                    details[5], // dob
                                    details[6]  // plan
                                );
                                System.out.println("Status: " + result);
                            } catch (Exception e) {
                                System.out.println("Error: " + e.getMessage());
                            }
                            break;
                            
                        case 2:
                            System.out.println("\n--- All Customers ---");
                            service.displayCustomerDetails();
                            break;
                            
                        case 3:
                            System.out.println("\n--- Sign In ---");
                            System.out.print("Enter email: ");
                            String email = sc.next();
                            System.out.print("Enter password: ");
                            String password = sc.next();
                            try {
                                Customer customer = service.signIn(email, password);
                                System.out.println("Login Successful! Welcome " + customer.getFirstName());
                            } catch (Exception e) {
                                System.out.println("Error: " + e.getMessage());
                            }
                            break;
                            
                        case 4:
                            System.out.println("\n--- Change Password ---");
                            System.out.print("Enter email: ");
                            String chgEmail = sc.next();
                            System.out.print("Enter old password: ");
                            String oldPass = sc.next();
                            System.out.print("Enter new password: ");
                            String newPass = sc.next();
                            try {
                                String result = service.changePassword(chgEmail, oldPass, newPass);
                                System.out.println("Status: " + result);
                            } catch (Exception e) {
                                System.out.println("Error: " + e.getMessage());
                            }
                            break;
                            
                        case 5:
                            System.out.println("\n--- Unsubscribe Customer ---");
                            System.out.print("Enter email to unsubscribe: ");
                            String unsubEmail = sc.next();
                            try {
                                String result = service.unsubscribeCustomer(unsubEmail);
                                System.out.println("Status: " + result);
                            } catch (Exception e) {
                                System.out.println("Error: " + e.getMessage());
                            }
                            break;
                            
                        case 6:
                            System.out.println("\n--- Search By Plan and Date of Birth ---");
                            System.out.println("Available plans: SILVER, GOLD, DIAMOND, PLATINUM");
                            System.out.print("Enter plan: ");
                            String searchPlan = sc.next().toUpperCase();
                            System.out.print("Enter date (yyyy-MM-dd) to search after: ");
                            String searchDate = sc.next();
                            try {
                                System.out.println("Customers with " + searchPlan + " plan born after " + searchDate + ":");
                                service.searchByPlanAndDate(searchPlan, searchDate);
                            } catch (Exception e) {
                                System.out.println("Error: " + e.getMessage());
                            }
                            break;
                            
                        case 7:
                            System.out.println("\n--- Customers Sorted by Email ---");
                            service.sortCustomersByEmail();
                            service.displayCustomerDetails();
                            break;
                            
                        case 0:
                            System.out.println("Thank you for using CMS. Goodbye!");
                            exit = true;
                            break;
                            
                        default:
                            System.out.println("Invalid choice! Please try again.");
                    }
                } catch (Exception e) {
                    System.out.println("Error: Invalid input. Please try again.");
                    sc.nextLine(); // Clear the invalid input
                }
            }
        } catch (Exception e) {
            System.out.println("An unexpected error occurred: " + e.getMessage());
            e.printStackTrace();
        }
    }
}

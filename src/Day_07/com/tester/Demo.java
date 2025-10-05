package Day_07.com.tester;

import java.util.Scanner;
import static Day_07.com.validations.ValidateSpeedRules.*;
import Day_07.com.exceptions.SpeedOutOfRangeException;

public class Demo {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            boolean exit = false;
            while (!exit) {
                System.out.println("\n===== Speed Validation System =====");
                System.out.println("1. Validate Speed");
                System.out.println("0. Exit");
                System.out.println("================================");
                System.out.print("Enter your choice: ");
                
                try {
                    int choice = sc.nextInt();
                    
                    switch (choice) {
                        case 1:
                            System.out.print("Enter vehicle speed (in km/h): ");
                            try {
                                validateSpeed(sc.nextInt());
                            } catch (SpeedOutOfRangeException e) {
                                System.out.println("Error: " + e.getMessage());
                            }
                            break;
                            
                        case 0:
                            exit = true;
                            System.out.println("Exiting the application. Goodbye!");
                            break;
                            
                        default:
                            System.out.println("Invalid choice. Please try again.");
                    }
                } catch (java.util.InputMismatchException e) {
                    System.out.println("Error: Please enter a valid number.");
                    sc.nextLine(); // Clear the invalid input
                } catch (Exception e) {
                    System.out.println("An unexpected error occurred: " + e.getMessage());
                    e.printStackTrace();
                }
                
                if (!exit) {
                    System.out.println("\nPress Enter to continue...");
                    sc.nextLine(); // Wait for user to press Enter
                    sc.nextLine(); // Consume the newline
                }
            }
        } catch (Exception e) {
            System.out.println("An unexpected error occurred: " + e.getMessage());
            e.printStackTrace();
        }
        
        System.out.println("\nApplication has ended.");
    }
}

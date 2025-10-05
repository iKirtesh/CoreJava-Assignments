package Day_18.com.student.ui;

import java.util.Scanner;
import Day_18.com.student.service.StudentService;
import Day_18.com.student.service.StudentServiceImpl;

public class Tester {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            StudentService service = new StudentServiceImpl();
            boolean flag = false;
            
            while (!flag) {
                System.out.println("\n===== Student Management System =====");
                System.out.println("0. Exit");
                System.out.println("1. Add Student");
                System.out.println("2. Display All Students");
                System.out.println("3. Cancel Admission");
                System.out.println("4. Search Student by Email");
                System.out.println("5. Search Students by Course");
                System.out.println("6. Sort Students by Email");
                System.out.println("7. Sort Students by Course and Date of Birth");
                System.out.println("===================================");
                System.out.print("Enter your choice: ");
                
                try {
                    int choice = sc.nextInt();
                    sc.nextLine(); // Consume newline
                    
                    switch (choice) {
                        case 0:
                            flag = true;
                            System.out.println("Thank you for using Student Management System!");
                            break;
                            
                        case 1:
                            System.out.println("\n--- Register New Student ---");
                            System.out.println("Enter student details in the following format:");
                            System.out.println("Name Email Marks Course(DBT/PYTHON/MERN/WEBJAVA/DEVOPS) DateOfBirth(YYYY-MM-DD)");
                            try {
                                String[] input = sc.nextLine().split(" ");
                                String name = input[0];
                                String email = input[1];
                                int marks = Integer.parseInt(input[2]);
                                String course = input[3].toUpperCase();
                                String dob = input[4];
                                
                                System.out.println("Status: " + 
                                    service.registerStudent(name, email, marks, course, dob));
                            } catch (Exception e) {
                                System.out.println("Error: Invalid input format. " + e.getMessage());
                            }
                            break;
                            
                        case 2:
                            System.out.println("\n--- All Registered Students ---");
                            service.display();
                            break;
                            
                        case 3:
                            System.out.print("\nEnter student email to cancel admission: ");
                            String cancelEmail = sc.nextLine();
                            try {
                                System.out.println("Status: " + service.cancleAdmission(cancelEmail));
                            } catch (Exception e) {
                                System.out.println("Error: " + e.getMessage());
                            }
                            break;
                            
                        case 4:
                            System.out.print("\nEnter student email to search: ");
                            String searchEmail = sc.nextLine();
                            try {
                                System.out.println("Search Result: " + service.searchStudent(searchEmail));
                            } catch (Exception e) {
                                System.out.println("Error: " + e.getMessage());
                            }
                            break;
                            
                        case 5:
                            System.out.print("\nEnter course name to search students (DBT/PYTHON/MERN/WEBJAVA/DEVOPS): ");
                            String course = sc.nextLine();
                            try {
                                System.out.println("\n" + service.searchStudentByCourse(course));
                            } catch (Exception e) {
                                System.out.println("Error: " + e.getMessage());
                            }
                            break;
                            
                        case 6:
                            System.out.println("\n--- Students Sorted by Email ---");
                            service.sortByEmail();
                            break;
                            
                        case 7:
                            System.out.println("\n--- Students Sorted by Course and Date of Birth ---");
                            service.sortByCourseAndDob();
                            break;
                            
                        default:
                            System.out.println("Invalid choice. Please try again.");
                    }
                } catch (Exception e) {
                    System.out.println("Error: Invalid input. " + e.getMessage());
                    sc.nextLine(); // Clear the scanner buffer
                }
            }
        } catch (Exception e) {
            System.out.println("An unexpected error occurred: " + e.getMessage());
            e.printStackTrace();
        }
    }
}

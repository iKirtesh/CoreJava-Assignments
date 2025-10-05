package Day_05.event;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class EventManagement {
    private List<Participant> participants;
    private int capacity;
    private Scanner scanner;

    public EventManagement(int capacity) {
        this.capacity = capacity;
        this.participants = new ArrayList<>(capacity);
        this.scanner = new Scanner(System.in);
    }

    public void displayMenu() {
        boolean exit = false;
        
        while (!exit) {
            System.out.println("\n===== Event Management System =====");
            System.out.println("1. Register Student");
            System.out.println("2. Register Faculty");
            System.out.println("3. Display all participants");
            System.out.println("4. Display participant by seat number");
            System.out.println("5. Student Evaluation By Faculty");
            System.out.println("6. Feedback submission By student");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline
            
            switch (choice) {
                case 1:
                    registerStudent();
                    break;
                case 2:
                    registerFaculty();
                    break;
                case 3:
                    displayAllParticipants();
                    break;
                case 4:
                    displayParticipantBySeatNo();
                    break;
                case 5:
                    evaluateStudent();
                    break;
                case 6:
                    submitFeedback();
                    break;
                case 0:
                    exit = true;
                    System.out.println("Thank you for using the Event Management System!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
        
        scanner.close();
    }

    private void registerStudent() {
        if (participants.size() >= capacity) {
            System.out.println("Event is at full capacity! Cannot register more participants.");
            return;
        }
        
        System.out.println("\n--- Register New Student ---");
        System.out.print("Enter student name: ");
        String name = scanner.nextLine();
        
        System.out.print("Enter email: ");
        String email = scanner.nextLine();
        
        System.out.print("Enter phone number: ");
        String phone = scanner.nextLine();
        
        System.out.print("Enter course: ");
        String course = scanner.nextLine();
        
        Student student = new Student(name, email, phone, course);
        participants.add(student);
        
        System.out.println("Student registered successfully! Seat Number: " + student.getSeatNo());
    }

    private void registerFaculty() {
        if (participants.size() >= capacity) {
            System.out.println("Event is at full capacity! Cannot register more participants.");
            return;
        }
        
        System.out.println("\n--- Register New Faculty ---");
        System.out.print("Enter faculty name: ");
        String name = scanner.nextLine();
        
        System.out.print("Enter email: ");
        String email = scanner.nextLine();
        
        System.out.print("Enter phone number: ");
        String phone = scanner.nextLine();
        
        System.out.print("Enter department: ");
        String department = scanner.nextLine();
        
        Faculty faculty = new Faculty(name, email, phone, department);
        participants.add(faculty);
        
        System.out.println("Faculty registered successfully! Seat Number: " + faculty.getSeatNo());
    }

    private void displayAllParticipants() {
        if (participants.isEmpty()) {
            System.out.println("No participants registered yet.");
            return;
        }
        
        System.out.println("\n--- All Participants ---");
        for (Participant p : participants) {
            System.out.println(p);
        }
    }

    private void displayParticipantBySeatNo() {
        System.out.print("\nEnter seat number: ");
        int seatNo = scanner.nextInt();
        scanner.nextLine(); // Consume newline
        
        for (Participant p : participants) {
            if (p.getSeatNo() == seatNo) {
                System.out.println("\n--- Participant Details ---");
                System.out.println(p);
                return;
            }
        }
        
        System.out.println("No participant found with seat number: " + seatNo);
    }

    private void evaluateStudent() {
        System.out.println("\n--- Student Evaluation ---");
        System.out.print("Enter faculty seat number: ");
        int facultySeatNo = scanner.nextInt();
        scanner.nextLine(); // Consume newline
        
        // Verify faculty
        boolean isFaculty = false;
        for (Participant p : participants) {
            if (p.getSeatNo() == facultySeatNo && p instanceof Faculty) {
                isFaculty = true;
                break;
            }
        }
        
        if (!isFaculty) {
            System.out.println("Invalid faculty seat number or not a faculty member!");
            return;
        }
        
        System.out.print("Enter student name: ");
        String studentName = scanner.nextLine();
        
        System.out.print("Enter grade (A+, A, B+, B, C+, C): ");
        String grade = scanner.nextLine().toUpperCase();
        
        // Find and update student grade
        for (Participant p : participants) {
            if (p instanceof Student && p.getName().equalsIgnoreCase(studentName)) {
                ((Student) p).setGrade(grade);
                System.out.println("Grade updated successfully for " + studentName);
                return;
            }
        }
        
        System.out.println("Student not found with name: " + studentName);
    }

    private void submitFeedback() {
        System.out.println("\n--- Submit Feedback ---");
        System.out.print("Enter your seat number (student): ");
        int studentSeatNo = scanner.nextInt();
        scanner.nextLine(); // Consume newline
        
        // Verify student
        boolean isStudent = false;
        for (Participant p : participants) {
            if (p.getSeatNo() == studentSeatNo && p instanceof Student) {
                isStudent = true;
                break;
            }
        }
        
        if (!isStudent) {
            System.out.println("Invalid student seat number!");
            return;
        }
        
        System.out.print("Enter faculty name: ");
        String facultyName = scanner.nextLine();
        
        System.out.print("Enter your feedback: ");
        String feedback = scanner.nextLine();
        
        // In a real application, you would store this feedback in a database
        System.out.println("\n--- Feedback Submitted Successfully ---");
        System.out.println("Student Seat No: " + studentSeatNo);
        System.out.println("Faculty: " + facultyName);
        System.out.println("Feedback: " + feedback);
    }
}

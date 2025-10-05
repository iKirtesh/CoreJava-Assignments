package Day_05.event;

import java.util.Scanner;

public class EventApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("===== Welcome to Event Management System =====");
        System.out.print("Enter event capacity: ");
        int capacity = scanner.nextInt();
        
        EventManagement event = new EventManagement(capacity);
        event.displayMenu();
        
        scanner.close();
    }
}

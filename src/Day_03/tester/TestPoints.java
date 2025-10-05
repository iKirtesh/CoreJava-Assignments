package Day_03.tester;

import java.util.Scanner;

public class TestPoints {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        // Get the number of points to plot
        System.out.print("How many points to plot? ");
        tester.Point2D[] points = new tester.Point2D[sc.nextInt()];
        int pointCount = 0;
        
        int choice;
        do {
            System.out.println("\n--- Menu ---");
            System.out.println("1. Plot a point");
            System.out.println("2. Display all points");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            
            choice = sc.nextInt();
            
            switch (choice) {
                case 1:
                    // Plot a point
                    System.out.print("Enter array index (0 to " + (points.length - 1) + "): ");
                    int index = sc.nextInt();
                    
                    // Validate index
                    if (index < 0 || index >= points.length) {
                        System.out.println("Error: Invalid index! Please enter a value between 0 and " + (points.length - 1));
                        break;
                    }
                    
                    // Check if point already exists at this index
                    if (points[index] != null) {
                        System.out.println("Point already exists at index " + index + ": " + points[index]);
                        System.out.print("Do you want to update it? (y/n): ");
                        if (!sc.next().equalsIgnoreCase("y")) {
                            break;
                        }
                    } else {
                        pointCount++;
                    }
                    
                    // Get point coordinates
                    System.out.print("Enter x coordinate: ");
                    double x = sc.nextDouble();
                    System.out.print("Enter y coordinate: ");
                    double y = sc.nextDouble();
                    
                    // Create and store the point
                    points[index] = new tester.Point2D(x, y);
                    System.out.println("Point plotted successfully at index " + index);
                    break;
                    
                case 2:
                    // Display all points
                    System.out.println("\n--- All Plotted Points ---");
                    System.out.println("Total points plotted: " + pointCount + "/" + points.length);
                    
                    for (int i = 0; i < points.length; i++) {
                        System.out.print("Index " + i + ": ");
                        if (points[i] != null) {
                            System.out.println(points[i]);
                        } else {
                            System.out.println("[Empty]");
                        }
                    }
                    break;
                    
                case 0:
                    System.out.println("Exiting...");
                    break;
                    
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
            
        } while (choice != 0);
        
        sc.close();
    }
}

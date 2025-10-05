package Day_02;
import java.util.Scanner;

public class TestPoint {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // 4.6 Accept coordinates for first point
        System.out.println("Enter coordinates for Point 1 (x y): ");
        int x1 = scanner.nextInt();
        int y1 = scanner.nextInt();
        Point2D p1 = new Point2D(x1, y1);
        
        // 4.6 Accept coordinates for second point
        System.out.println("Enter coordinates for Point 2 (x y): ");
        int x2 = scanner.nextInt();
        int y2 = scanner.nextInt();
        Point2D p2 = new Point2D(x2, y2);
        
        // 4.7 Display coordinates of both points
        System.out.println("Point 1: " + p1.show());
        System.out.println("Point 2: " + p2.show());
        
        // 4.8 & 4.9 Check if points are same and calculate distance if different
        if (p1.isEqual(p2)) {
            System.out.println("SAME: The points are identical.");
        } else {
            System.out.println("DIFFERENT: The points are not the same.");
            double distance = p1.calculateDistance(p2);
            System.out.printf("Distance between points: %.2f%n", distance);
        }
        
        scanner.close();
    }
}

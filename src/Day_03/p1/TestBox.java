package Day_03.p1;

import java.util.Scanner;

public class TestBox {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        // Create an array of Box objects
        System.out.println("Enter number of boxes to create:");
        p1.Box[] boxes = new p1.Box[sc.nextInt()];
        
        // Initialize boxes with user input
        for (int i = 0; i < boxes.length; i++) {
            System.out.println("Enter width, depth, and height for box " + (i + 1) + ":");
            double w = sc.nextDouble();
            double d = sc.nextDouble();
            double h = sc.nextDouble();
            boxes[i] = new p1.Box(w, d, h);
        }
        
        // Double the width of boxes with volume < 100
        System.out.println("\nDoubling width of boxes with volume < 100...");
        for (p1.Box box : boxes) {
            if (box.getVolume() < 100) {
                System.out.println("Doubling width for box: " + box.getBoxDimensions());
                box.setWidth(box.getWidth() * 2);
            }
        }
        
        // Display final dimensions of all boxes
        System.out.println("\nFinal box dimensions:");
        for (p1.Box box : boxes) {
            System.out.println(box.getBoxDimensions() + " (Volume: " + box.getVolume() + ")");
        }
        
        sc.close();
    }
}

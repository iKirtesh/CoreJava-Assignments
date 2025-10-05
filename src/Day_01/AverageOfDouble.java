package Day_01;

import java.util.Scanner;

public class AverageOfDouble {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double sum = 0;
        System.out.println("Enter 5 double values:");
        for (int i = 0; i < 5; i++) {
            System.out.print("Enter value " + (i+1) + ": ");
            sum += sc.nextDouble();
        }
        sc.close();
        System.out.println("Average of 5 Doubles = " + (sum / 5));
    }
}

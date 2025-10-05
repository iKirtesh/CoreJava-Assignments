package Day_01;

import java.util.Scanner;

public class Hotel {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;
        double bill = 0;

        System.out.println("Welcome to the Hotel!");
        System.out.println("Select Food Items From Menu!");

        do {
            System.out.println("\nMenu:");
            System.out.println("0. Generate Bill");
            System.out.println("1. Dosa   - 80");
            System.out.println("2. Samosa - 20");
            System.out.println("3. Idli   - 35");

            System.out.print("Choice = ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Number of Dosas: ");
                    int dosa = sc.nextInt();
                    bill += 80 * dosa;
                    System.out.println("Current bill = " + bill);
                    break;

                case 2:
                    System.out.print("Enter Number of Samosas: ");
                    int samosa = sc.nextInt();
                    bill += 20 * samosa;
                    System.out.println("Current bill = " + bill);
                    break;

                case 3:
                    System.out.print("Enter Number of Idlis: ");
                    int idli = sc.nextInt();
                    bill += 35 * idli;
                    System.out.println("Current bill = " + bill);
                    break;

                case 0:
                    choice = -1;
                    break;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        } while (choice != -1);

        System.out.println("\nFinal Bill = " + bill);
        System.out.println("Thank you! Visit Again!");
        sc.close();
    }
}

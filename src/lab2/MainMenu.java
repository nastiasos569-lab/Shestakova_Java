package lab2;

import java.util.Scanner;

public class MainMenu {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\nLAB 2 : Variant 25 ");
            System.out.println("1 - Task 1 (y = ln(x), if)");
            System.out.println("2 - Task 2 (max of two)");
            System.out.println("3 - Task 3 (transport, switch)");
            System.out.println("4 - Task 4 (positive/negative, ternary)");
            System.out.println("5 - Task 5 (multiplication table)");
            System.out.println("6 - Task 6 (skip zeros, continue)");
            System.out.println("0 - Exit");
            System.out.print("Enter task number: ");

            while (!sc.hasNextInt()) {
                System.out.println("Error: enter integer value.");
                sc.next();
            }

            choice = sc.nextInt();

            switch (choice) {
                case 1 -> Task1.run();
                case 2 -> Task2.run();
                case 3 -> Task3.run();
                case 4 -> Task4.run();
                case 5 -> Task5.run();
                case 6 -> Task6.run();
                case 0 -> System.out.println("Program finished.");
                default -> System.out.println("Invalid option.");
            }

        } while (choice != 0);

        sc.close();
    }
}
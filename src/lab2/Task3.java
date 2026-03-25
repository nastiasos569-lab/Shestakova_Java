package lab2;

import java.util.Scanner;

public class Task3 {
    public static void run() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter transport code (1-3): ");
        int code = sc.nextInt();

        switch (code) {
            case 1 -> System.out.println("Car");
            case 2 -> System.out.println("Train");
            case 3 -> System.out.println("Plane");
            default -> System.out.println("Invalid code");
        }
    }
}
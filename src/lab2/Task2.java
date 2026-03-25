package lab2;

import java.util.Scanner;

public class Task2 {
    public static void run() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a: ");
        double a = sc.nextDouble();

        System.out.print("Enter b: ");
        double b = sc.nextDouble();

        if (a > b) {
            System.out.println("Greater: " + a);
        } else if (b > a) {
            System.out.println("Greater: " + b);
        } else {
            System.out.println("Numbers are equal");
        }
    }
}

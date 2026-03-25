package lab2;

import java.util.Scanner;

public class Task4 {
    public static void run() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number: ");
        double n = sc.nextDouble();

        String result = (n >= 0) ? "positive" : "negative";
        System.out.println(result);
    }
}
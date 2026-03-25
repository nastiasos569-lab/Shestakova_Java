package lab2;
import java.util.Scanner;

public class Task1 {
    public static void run() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter x: ");
        double x = sc.nextDouble();

        if (x > 1) {
            double y = Math.log(x);
            System.out.println("y = " + y);
        } else {
            System.out.println("x must be > 1");
        }
    }
}
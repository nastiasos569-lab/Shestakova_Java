package lab2;

import java.util.Scanner;

public class Task6 {
    public static void run() {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter numbers (0 will be skipped, -1 to stop):");

        while (true) {
            int num = sc.nextInt();

            if (num == -1) {
                break;
            }

            if (num == 0) {
                continue;
            }

            System.out.println("You entered: " + num);
        }

        System.out.println("Finished");
    }
}
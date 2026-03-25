package lab1;

import java.util.Scanner;

public class MainMenu {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\nМЕНЮ");
            System.out.println("1 - Обчислити y = sqrt(x^2 + 4)");
            System.out.println("2 - Площа квадрата");
            System.out.println("3 - Довжина вектора");
            System.out.println("4 - Обчислити a^6");
            System.out.println("5 - Перевести секунди в HH:MM:SS");
            System.out.println("0 - Вихід");
            System.out.print("Ваш вибір: ");

            if (scan.hasNextInt()) {
                choice = scan.nextInt();
            } else {
                System.out.println("Помилка: введіть число!");
                scan.next();
                choice = -1;
                continue;
            }

            switch (choice) {
                case 1:
                    Task1.run();
                    break;
                case 2:
                    Task2.run();
                    break;
                case 3:
                    Task3.run();
                    break;
                case 4:
                    Task4.run();
                    break;
                case 5:
                    Task5.run();
                    break;
                case 0:
                    System.out.println("Вихід з програми...");
                    break;
                default:
                    System.out.println("Невірний вибір!");
            }

        } while (choice != 0);

        scan.close();
    }
}
package lab4;

import java.util.*;
import lab4.tasks.Box;
import lab4.tasks.ErasureDemo;
import lab4.tasks.Pair;
import lab4.tasks.WildcardDemo;
import lab4.tasks.NumericStats;
import lab4.tasks.Utils;

public class MainMenu {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice = -1;

        do {
            System.out.println("\n=== Головне меню ===");
            System.out.println("1. Демонстрація Box");
            System.out.println("2. Демонстрація Pair");
            System.out.println("3. Використання Utils");
            System.out.println("4. Статистика NumericStats");
            System.out.println("5. Демонстрація WildcardDemo");
            System.out.println("6. Демонстрація ErasureDemo");
            System.out.println("0. Вихід");
            System.out.print("Виберіть опцію: ");

            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();
                scanner.nextLine();
            } else {
                System.out.println("Помилка: введіть число від 0 до 6.");
                scanner.nextLine();
                continue;}


            switch (choice) {
                case 1 -> {
                    Box<String> box = new Box<>("Hello");
                    System.out.println("Box value: " + box.getValue());
                }
                case 2 -> {
                    Pair<Long, String> pair = new Pair<>(100L, "Java");
                    System.out.println("Pair key: " + pair.getKey());
                    System.out.println("Pair value: " + pair.getValue());
                }
                case 3 -> {
                    String[] arr = {"A", "B", "C"};
                    Utils.printArray(arr);
                    System.out.println("Max(10, 20): " + Utils.max(10, 20));
                }
                case 4 -> {
                    Integer[] nums = {1, 2, 3, 4, 5};
                    NumericStats<Integer> stats = new NumericStats<>(nums);
                    System.out.println("Sum: " + stats.sum());
                    System.out.println("Average: " + stats.average());
                    System.out.println("Min: " + stats.min());
                    System.out.println("Max: " + stats.max());
                }
                case 5 -> {
                    List<String> list1 = Arrays.asList("A", "B");
                    WildcardDemo.printList(list1);

                    List<Integer> list2 = Arrays.asList(1, 2, 3);
                    WildcardDemo.sumNumbers(list2);

                    List<Number> list3 = new ArrayList<>();
                    WildcardDemo.addNumbers(list3);
                    System.out.println("Numbers added: " + list3);
                }
                case 6 -> ErasureDemo.run();
                case 0 -> System.out.println("Вихід з програми...");
                default -> System.out.println("Невірний вибір. Спробуйте ще раз.");
            }

        } while (choice != 0);

        scanner.close();
    }
}
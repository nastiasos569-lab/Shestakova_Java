package lab3;


import lab3.io.Input;
import lab3.tasks.Array1DTask;
import lab3.tasks.Array2DTask;
import lab3.tasks.ArrayObjectTask;
import lab3.tasks.JaggedArrayTask;

public class Main {

    public static void main(String[] args) {
        boolean exit = false;

        while (!exit) {
            System.out.println("=== LAB3 MENU ===");
            System.out.println("1. Array1DTask (1D array)");
            System.out.println("2. Array2DTask (2D array)");
            System.out.println("3. ArrayObjectTask (jagged array)");
            System.out.println("4. JaggedArrayTask (students array)");
            System.out.println("0. Exit");
            int choice = Input.readInt("Enter your choice: ");

            System.out.println();

            switch (choice) {
                case 1:
                    Array1DTask array1DTask = new Array1DTask();
                    array1DTask.executeTask();
                    break;
                case 2:
                    Array2DTask array2DTask = new Array2DTask();
                    array2DTask.executeTask();
                    break;
                case 3:
                    ArrayObjectTask arrayObjectTask = new ArrayObjectTask();
                    arrayObjectTask.executeTask();
                    break;
                case 4:
                    JaggedArrayTask jaggedArrayTask = new JaggedArrayTask();
                    jaggedArrayTask.executeTask();
                    break;
                case 0:
                    System.out.println("Exiting program. Goodbye!");
                    exit = true;
                    break;
                default:
                    System.out.println("Invalid choice. Please select again.");
            }

            System.out.println();
        }
    }
}
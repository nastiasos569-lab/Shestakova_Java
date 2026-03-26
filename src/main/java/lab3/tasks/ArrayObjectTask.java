package lab3.tasks;
import lab3.config.Variant25Config;

public class ArrayObjectTask {

    private int[][] jaggedArray;

    public ArrayObjectTask() {
        jaggedArray = new int[Variant25Config.JAG_ROWS][];
    }

    public void fillArray() {
        for (int i = 0; i < Variant25Config.JAG_ROWS; i++) {
            int length = Variant25Config.JAG_BASE + (i % 3);
            jaggedArray[i] = new int[length];
            for (int k = 0; k < length; k++) {
                jaggedArray[i][k] = (i + 1) * 100 + (k + 1);
            }
        }
    }

    public void printArray() {
        for (int i = 0; i < Variant25Config.JAG_ROWS; i++) {
            for (int k = 0; k < jaggedArray[i].length; k++) {
                System.out.print(jaggedArray[i][k] + "\t");
            }
            System.out.println();
        }
        System.out.println();
    }

    public void executeTask() {
        fillArray();
        System.out.println("Jagged array:");
        printArray();
    }
}
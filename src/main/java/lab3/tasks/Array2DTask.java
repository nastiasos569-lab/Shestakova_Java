package lab3.tasks;

import lab3.config.Variant25Config;

public class Array2DTask {

    private int[][] m;

    public Array2DTask() {
        m = new int[Variant25Config.ROWS][Variant25Config.COLS];
    }

    public void fillArray() {
        for (int i = 0; i < Variant25Config.ROWS; i++) {
            for (int j = 0; j < Variant25Config.COLS; j++) {
                m[i][j] = (i + 1) * 10 + (j + 1);
            }
        }
    }

    public void printArray() {
        for (int i = 0; i < Variant25Config.ROWS; i++) {
            for (int j = 0; j < Variant25Config.COLS; j++) {
                System.out.print(m[i][j] + "\t");
            }
            System.out.println();
        }
        System.out.println();
    }

    public void swapRows(int row1, int row2) {
        int[] temp = m[row1];
        m[row1] = m[row2];
        m[row2] = temp;
    }

    public void swapCols(int col1, int col2) {
        for (int i = 0; i < Variant25Config.ROWS; i++) {
            int temp = m[i][col1];
            m[i][col1] = m[i][col2];
            m[i][col2] = temp;
        }
    }
    public void executeTask() {
        System.out.println("Original array:");
        fillArray();
        printArray();

        swapRows(Variant25Config.ROW1, Variant25Config.ROW2);
        System.out.println("After swapping rows " + Variant25Config.ROW1 + " and " + Variant25Config.ROW2 + ":");
        printArray();

        swapCols(Variant25Config.COL1, Variant25Config.COL2);
        System.out.println("After swapping columns " + Variant25Config.COL1 + " and " + Variant25Config.COL2 + ":");
        printArray();
    }
}
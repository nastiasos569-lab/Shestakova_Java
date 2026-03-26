package lab3.tasks;
import lab3.config.Variant25Config;
import java.util.Arrays;

public class Array1DTask {

    private int[] x;

    public Array1DTask() {
        x = new int[Variant25Config.N];
    }

    public void fillArray() {
        for (int i = 0; i < Variant25Config.N; i++) {
            x[i] = Variant25Config.A * i - Variant25Config.B;
        }
    }

    public void printArray() {
        System.out.println(Arrays.toString(x));
        System.out.println();
    }

    public void printStatistics() {
        if (x.length == 0) return;

        int min = x[0];
        int max = x[0];
        int sum = 0;

        for (int val : x) { // foreach
            if (val < min) min = val;
            if (val > max) max = val;
            sum += val;
        }

        System.out.println("Minimum element: " + min);
        System.out.println("Maximum element: " + max);
        System.out.println("Sum of elements: " + sum);
        System.out.println();
    }

    public void sortArray() {
        Arrays.sort(x);
    }

    public void swapElements(int i1, int i2) {
        if (i1 < 0 || i1 >= x.length || i2 < 0 || i2 >= x.length) return;

        int temp = x[i1];
        x[i1] = x[i2];
        x[i2] = temp;
    }

    public void compressArray() {
        int mode = Variant25Config.COMPRESS_MODE;
        int threshold = Variant25Config.COMPRESS_THRESHOLD;

        int[] temp = Arrays.stream(x)
                .filter(val -> {
                    switch (mode) {
                        case 1: return val >= 0;
                        case 2: return val != 0;
                        case 3: return val % 2 != 0;
                        case 4: return val >= threshold;
                        default: return true;
                    }
                })
                .toArray();

        x = temp;
    }

    public void demonstrateCopying() {
        int[] copyAssign = x;
        System.out.println("copyAssign equals x: " + Arrays.equals(x, copyAssign));

        int[] copyClone = x.clone();
        System.out.println("copyClone equals x: " + Arrays.equals(x, copyClone));

        int[] copyCopyOf = Arrays.copyOf(x, x.length);
        System.out.println("copyCopyOf equals x: " + Arrays.equals(x, copyCopyOf));

        int[] copyArrayCopy = new int[x.length];
        System.arraycopy(x, 0, copyArrayCopy, 0, x.length);
        System.out.println("copyArrayCopy equals x: " + Arrays.equals(x, copyArrayCopy));
        System.out.println();
    }

    public void executeTask() {
        fillArray();
        System.out.println("Original array:");
        printArray();

        printStatistics();

        sortArray();
        System.out.println("Sorted array:");
        printArray();

        swapElements(Variant25Config.I1, Variant25Config.I2);
        System.out.println("After swapping elements at indices " + Variant25Config.I1 + " and " + Variant25Config.I2 + ":");
        printArray();

        compressArray();
        System.out.println("After compression (mode " + Variant25Config.COMPRESS_MODE + "):");
        printArray();

        demonstrateCopying();
    }
}
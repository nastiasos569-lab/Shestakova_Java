package lab4.tasks;

public class NumericStats<T extends Number> {

    private T[] numbers;

    public NumericStats(T[] numbers) {
        this.numbers = numbers;
    }

    public double sum() {
        double s = 0;
        for (T n : numbers) {
            s += n.doubleValue();
        }
        return s;
    }

    public double average() {
        return sum() / numbers.length;
    }

    public T min() {
        T min = numbers[0];
        for (T n : numbers) {
            if (n.doubleValue() < min.doubleValue()) {
                min = n;
            }
        }
        return min;
    }

    public T max() {
        T max = numbers[0];
        for (T n : numbers) {
            if (n.doubleValue() > max.doubleValue()) {
                max = n;
            }
        }
        return max;
    }
}
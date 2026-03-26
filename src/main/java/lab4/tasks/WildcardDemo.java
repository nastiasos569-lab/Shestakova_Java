package lab4.tasks;
import java.util.List;

public class WildcardDemo {

    // ?
    public static void printList(List<?> list) {
        for (Object obj : list) {
            System.out.println(obj);
        }
    }

    // ? extends Number
    public static void sumNumbers(List<? extends Number> list) {
        double sum = 0;
        for (Number n : list) {
            sum += n.doubleValue();
        }
        System.out.println("Sum = " + sum);
    }

    // ? super Integer
    public static void addNumbers(List<? super Integer> list) {
        list.add(10);
        list.add(20);

        for (Object obj : list) {
            System.out.println(obj);
        }
    }
}

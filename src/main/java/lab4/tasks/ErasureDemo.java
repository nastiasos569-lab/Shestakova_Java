package lab4.tasks;

import java.util.ArrayList;
import java.util.List;

public class ErasureDemo {

    public static void run() {

        List<String> list1 = new ArrayList<>();
        List<Integer> list2 = new ArrayList<>();

        System.out.println(list1.getClass());
        System.out.println(list2.getClass());

        System.out.println(list1.getClass() == list2.getClass()); // true

    }
}
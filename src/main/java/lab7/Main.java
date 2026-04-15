package lab7;
import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {

        List<Sensor> sensors = new ArrayList<>();
        sensors.add(new Sensor(1, "Temperature", 45));
        sensors.add(new Sensor(2, "Pressure", 60));
        sensors.add(new Sensor(3, "Humidity", 75));
        sensors.add(new Sensor(4, "Temperature", 30));
        sensors.add(new Sensor(5, "Pressure", 90));
        sensors.add(new Sensor(6, "Humidity", 120));
        sensors.add(new Sensor(7, "Gas", 550));

        System.out.println("=== Початковий список ===");
        sensors.forEach(System.out::println);
        System.out.println("\n=== Фільтрація: value > 50 ===");
        sensors.stream()
                .filter(s -> s.getValue() > 50)
                .forEach(System.out::println);
        System.out.println("\n=== Map: список типів ===");
        List<String> types = sensors.stream()
                .map(Sensor::getType)
                .toList();
        types.forEach(System.out::println);
        System.out.println("\n=== Сортування за value (зростання) ===");
        sensors.stream()
                .sorted(Comparator.comparingInt(Sensor::getValue))
                .forEach(System.out::println);
        System.out.println("\n=== Середнє значення (Stream) ===");
        double avg = sensors.stream()
                .mapToInt(Sensor::getValue)
                .average()
                .orElse(0);
        System.out.println("Середнє = " + avg);
        System.out.println("\n=== Середнє значення (for) ===");
        int sum = 0;
        for (Sensor s : sensors) {
            sum += s.getValue();
        }
        double avgFor = (double) sum / sensors.size();
        System.out.println("Середнє = " + avgFor);
        System.out.println("\n=== Чи є value > 500 ===");
        boolean exists = sensors.stream()
                .anyMatch(s -> s.getValue() > 500);
        System.out.println("Результат: " + exists);
    }
}

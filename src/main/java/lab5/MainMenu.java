package lab5;

import java.util.*;

public class MainMenu {

    public static void main(String[] args) {
        // 1 Початковий список
        List<Student> students = StudentGenerator.generateStudents(80);
        System.out.println("=== INITIAL LIST ===");
        students.forEach(System.out::println);
        // 2 Сортування через Comparable (по grade)
        Collections.sort(students);
        System.out.println("\n=== SORTED BY GRADE (Comparable) ===");
        students.forEach(System.out::println);
        // 3 Сортування через Comparator (по id)
        students.sort(new StudentIdComparator());
        System.out.println("\n=== SORTED BY ID (Comparator) ===");
        students.forEach(System.out::println);
        // 4️ Демонстрація HashSet
        System.out.println("\n=== HASHSET DEMONSTRATION ===");
        Set<Student> set = new HashSet<>(students);
        System.out.println("HashSet size: " + set.size());
        System.out.println("Elements in HashSet:");
        set.forEach(System.out::println);
        // 5️ Демонстрація HashMap
        System.out.println("\n=== HASHMAP DEMONSTRATION ===");
        Map<Integer, Student> map = new HashMap<>();
        for (Student s : students) {
            map.put(s.getId(), s);
        }
        int searchId = 10;
        System.out.println("Searching student with id = " + searchId);
        System.out.println("Found: " + map.get(searchId));
        // 6️ Експеримент продуктивності
        System.out.println("\n=== PERFORMANCE TEST (HashMap get) ===");
        measurePerformance(map, 50);
        measurePerformance(map, 1000);
        measurePerformance(map, 10000);
        // 7️ Експеримент з колізіями
        System.out.println("\n=== COLLISION TEST ===");
        System.out.println("\nNORMAL hashCode:");
        Student.setUseBadHash(false);
        testCollisions(10000);
        System.out.println("\nBAD hashCode (return 1):");
        Student.setUseBadHash(true);
        testCollisions(10000);
    }

    private static void measurePerformance(Map<Integer, Student> map, int iterations) {

        long start = System.nanoTime();
        for (int i = 0; i < iterations; i++) {
            map.get((i % map.size()) + 1);
        }
        long end = System.nanoTime();
        System.out.println("Iterations: " + iterations +
                " | Time: " + (end - start) + " ns");
    }
    private static void testCollisions(int count) {

        List<Student> students = StudentGenerator.generateStudents(count);
        Map<Student, String> map = new HashMap<>();

        for (Student s : students) {
            map.put(s, "value");
        }
        long start = System.nanoTime();
        for (Student s : students) {
            map.get(s);
        }
        long end = System.nanoTime();

        System.out.println("Time for " + count + " elements: "
                + (end - start) + " ns");
    }
}
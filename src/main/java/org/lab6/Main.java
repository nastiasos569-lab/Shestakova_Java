package org.lab6;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.function.*;

public class Main {

    public static void main(String[] args) {
        ArrayList<Ticket> tickets = new ArrayList<>();
        tickets.add(new Ticket(1, "Concert", 50));
        tickets.add(new Ticket(2, "Cinema", 25));
        tickets.add(new Ticket(3, "Theatre", 70));
        tickets.add(new Ticket(4, "Football", 20));
        tickets.add(new Ticket(5, "MMA", 10));

        System.out.println("=== 1. INITIAL LIST ===");
        tickets.forEach(System.out::println);

        System.out.println("\n=== 2. ANONYMOUS CLASS ===");
        Printer<Ticket> printerAnon = new Printer<Ticket>() {
            @Override
            public void print(Ticket t) {
                System.out.println("Anonymous -> " + t.getEvent());
            }
        };
        tickets.forEach(printerAnon::print);

        System.out.println("\n=== 3. LAMBDA ===");
        Printer<Ticket> printerLambda =
                t -> System.out.println("Lambda -> " + t.getEvent());
        tickets.forEach(printerLambda::print);

        System.out.println("\n=== 4. SORT BY PRICE ===");
        tickets.sort(Comparator.comparingDouble(Ticket::getPrice));
        tickets.forEach(System.out::println);

        System.out.println("\n=== 5. FILTER (price >= 30) ===");
        Predicate<Ticket> expensive =
                t -> t.getPrice() >= 30;
        ArrayList<Ticket> filtered = new ArrayList<>(tickets);
        filtered.removeIf(t -> !expensive.test(t));
        filtered.forEach(System.out::println);

        System.out.println("\n=== 6. FUNCTION ===");
        Function<Ticket, Double> getPrice =
                Ticket::getPrice;
        filtered.forEach(t ->
                System.out.println(t.getEvent() + " -> " + getPrice.apply(t)));

        System.out.println("\n=== 7. CONSUMER ===");
        Consumer<Ticket> consumer =
                t -> System.out.println("Event: " + t.getEvent());
        filtered.forEach(consumer);

        System.out.println("\n=== 8. SUPPLIER ===");
        Supplier<Ticket> defaultTicket =
                () -> new Ticket(0, "Unknown", 0);
        System.out.println(defaultTicket.get());

        System.out.println("\n=== 9. METHOD REFERENCE ===");
        filtered.forEach(System.out::println);
    }
}
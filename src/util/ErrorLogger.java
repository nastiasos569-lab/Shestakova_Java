package util;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;

public class ErrorLogger {

    private static final String FILE = "error.log";

    public static void log(Exception e, String line) {

        String msg = LocalDateTime.now()
                + " | " + e.getClass().getSimpleName()
                + " | " + e.getMessage()
                + " | Line: " + line;

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE, true))) {
            writer.write(msg);
            writer.newLine();
        } catch (IOException ex) {
            System.out.println("Помилка запису в лог!");
        }
    }
}

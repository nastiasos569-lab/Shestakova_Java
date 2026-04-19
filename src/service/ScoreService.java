package service;

import model.Score;
import exception.InvalidScoreException;
import util.ErrorLogger;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

public class ScoreService {

    public void processFile(String input, String output) {

        List<Score> validScores = new ArrayList<>();

        // READ
        List<String> lines;
        try {
            lines = readFile(input);
        } catch (IOException e) {
            System.out.println("Помилка читання файлу!");
            return;
        }

        // PARSE + VALIDATE
        for (String line : lines) {
            try {
                int value = parse(line);
                validate(value);
                validScores.add(new Score(value));

            } catch (NumberFormatException | InvalidScoreException e) {
                ErrorLogger.log(e, line); // FIXED
            }
        }

        // PROCESS
        if (validScores.isEmpty()) {
            System.out.println("Немає валідних даних!");
            return;
        }

        double average = calculateAverage(validScores);
        double median = calculateMedian(validScores);

        // WRITE
        try {
            writeResult(output, average, median);
        } catch (IOException e) {
            System.out.println("Помилка запису!");
        }
    }

    // READ (try-with-resources)
    private List<String> readFile(String file) throws IOException {

        List<String> lines = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                lines.add(line);
            }
        }

        return lines;
    }

    private int parse(String line) {
        return Integer.parseInt(line.trim());
    }

    // throws
    private void validate(int value) throws InvalidScoreException {
        if (value < 0 || value > 100) {
            throw new InvalidScoreException("Score out of range: " + value);
        }
    }

    private double calculateAverage(List<Score> list) {
        return list.stream()
                .mapToInt(Score::getValue)
                .average()
                .orElse(0);
    }

    private double calculateMedian(List<Score> list) {

        List<Integer> values = list.stream()
                .map(Score::getValue)
                .sorted()
                .toList();

        int n = values.size();

        if (n % 2 == 0) {
            return (values.get(n / 2 - 1) + values.get(n / 2)) / 2.0;
        } else {
            return values.get(n / 2);
        }
    }

    // throws
    private void writeResult(String file, double avg, double median) throws IOException {

        List<String> result = List.of(
                "Average: " + avg,
                "Median: " + median
        );

        Files.write(Path.of(file), result);
    }
}
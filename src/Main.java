import service.ScoreService;

public class Main {

    public static void main(String[] args) {

        String input = "scores.txt";
        String output = "result.txt";

        ScoreService service = new ScoreService();
        service.processFile(input, output);

        System.out.println("Обробка завершена.");
    }
}
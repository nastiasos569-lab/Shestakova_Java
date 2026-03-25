package lab1;

public class Task5 {

    public static void run() {

        int t = 12890;

        int hours = t / 3600;
        int minutes = (t % 3600) / 60;
        int seconds = t % 60;

        System.out.printf("Час: %02d:%02d:%02d\n", hours, minutes, seconds);
    }
}
import java.time.Duration;
import java.time.LocalTime;
import java.util.Random;

public class TimeTrial {
    private static final Random random = new Random();
    private static final int VALUE = 1000000;

    public static void createArr(int size) {
        int[] x = new int[size];
        for (int i = 0; i < size; i++) {
            x[i] = random.nextInt(-VALUE, VALUE);
        }
    }

    public static void main(String[] args) {
        int len = args.length == 1 ? Integer.parseInt(args[0]) : 1024 * 1024;
        for (int i = 10000; i < len && i > 0; i += i) {
            LocalTime localTimeStart = LocalTime.now();
            createArr(i);
            Duration duration = Duration.between(LocalTime.now(), localTimeStart);
            System.out.printf("Створення масиву з %16d елементів зайняло:  %s\n", i, duration);
        }
    }
}

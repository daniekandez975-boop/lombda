import java.util.Arrays;
import java.util.Random;

public class Main {

    public static void main(String[] args) {


        int[] numbers = new Random()
                .ints(10, 1, 101)
                .toArray();


        System.out.println("Array elements:");
        Arrays.stream(numbers)
                .forEach(n -> System.out.print(n + " "));

        System.out.println();


        int min = Arrays.stream(numbers).min().getAsInt();
        int max = Arrays.stream(numbers).max().getAsInt();

        System.out.println("Minimum value: " + min);
        System.out.println("Maximum value: " + max);
    }
}

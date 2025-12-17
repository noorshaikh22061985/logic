import java.util.List;
import java.util.stream.Stream;

public class SumAverageExample {
    public static void main(String[] args) {

        List<Integer> numbers = List.of(10, 20, 30, 40, 50);

       //logic
        int sum = numbers.stream()
                .mapToInt(Integer::intValue)
                .sum();

        double avg = numbers.stream()
                .mapToInt(Integer::intValue)
                .average()
                .orElse(0.0);

        System.out.println("Sum = " + sum);
        System.out.println("Average = " + avg);

    }
}
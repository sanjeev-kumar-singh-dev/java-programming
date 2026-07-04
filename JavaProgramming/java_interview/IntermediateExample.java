package java_interview;
import java.util.*;
import java.util.stream.*;

public class IntermediateExample {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9);

        // Intermediate operations: filter and map
        List<Integer> result = numbers.stream()
                                      .filter(n -> n % 2 == 0)   // Only even numbers
                                      .map(n -> n * n)           // Square the even numbers
                                      .collect(Collectors.toList());  // Terminal operation to collect the results

        System.out.println(result); // Output: [4, 16, 36, 64]
    }
}

package basic;
import java.util.Arrays;
import java.util.Comparator;
import java.util.stream.IntStream;

public class SortArrayDescending {

    public static void main(String[] args) {
        int[] in = {11, 22, 33, 44};

        // Convert the int array to a stream of Integer objects
        int[] sortedArray = Arrays.stream(in)
                .boxed() // Convert int stream to Stream<Integer>
                .sorted(Comparator.reverseOrder()) // Sort in reverse order
                .mapToInt(Integer::intValue) // Convert back to int stream
                .toArray(); // Convert to int array

        System.out.println(Arrays.toString(sortedArray)); // Output: [44, 33, 22, 11]
    }
}
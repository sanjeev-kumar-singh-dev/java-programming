package java_interview;
import java.util.*;

public class ReverseListManual {
    public static void main(String[] args) {
        List<Integer> input = Arrays.asList(1, 2, 3, 4, 5);
        List<Integer> reversed = new ArrayList<Integer>();

        for (int i = input.size() - 1; i >= 0; i--) {
            reversed.add(input.get(i));
        }

        System.out.println(reversed); // Output: [5, 4, 3, 2, 1]
    }
}

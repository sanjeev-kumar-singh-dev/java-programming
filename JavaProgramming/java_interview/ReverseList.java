package java_interview;
import java.util.*;
import java.util.stream.*;

public class ReverseList {
    public static void main(String[] args) {
        List<Integer> input = Arrays.asList(1, 2, 3, 4, 5);

        List<Integer> reversed = IntStream.range(0, input.size())
                                          .mapToObj(i -> input.get(input.size() - 1 - i))
                                          .collect(Collectors.toList());

        System.out.println(reversed);  // Output: [5, 4, 3, 2, 1]
    }
}

package dsa;
import java.util.LinkedHashSet;
import java.util.stream.Collectors;

public class RemoveDuplicates {
    public static void main(String[] args) {
        String input = "success";

        String result = input.chars()
                .mapToObj(c -> String.valueOf((char) c))
                .collect(Collectors.toCollection(LinkedHashSet::new))
                .stream()
                .collect(Collectors.joining());

        System.out.println(result); // Output: progamin
    }
}

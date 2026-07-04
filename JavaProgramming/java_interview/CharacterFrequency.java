package java_interview;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class CharacterFrequency {
    public static void main(String[] args) {
        // Input string
        String input = "hello swiss how are you";

        // Using Java 8 streams to calculate the frequency of characters
        Map<Character, Long> frequencyMap = input.chars()  // Convert the string to a stream of characters
            .mapToObj(c -> (char) c)  // Convert int to Character
            .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));  // Group by character and count the occurrences

        // Display the frequency of each character
        frequencyMap.forEach((key, value) -> System.out.println(key + ": " + value));
    }
}

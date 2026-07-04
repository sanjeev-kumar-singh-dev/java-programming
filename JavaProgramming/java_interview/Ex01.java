package java_interview;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Ex01 {
public static void main(String[] args) {
	String input="hello sanjeev how are you bro..";
	
	
    // Using Java 8 streams to calculate the frequency of characters
    Map<Character, Long> frequencyMap = input.chars()  // Convert the string to a stream of characters
        .mapToObj(c -> (char) c)  // Convert int to Character
        .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));  // Group by character and count the occurrences

    // Display the frequency of each character
    frequencyMap.forEach((key, value) -> System.out.println(key + " : " + value));
}
	
	/*
	 * Map<Character,Long>
	 * freqMap=string.chars().mapToObj(c-> (char)c).collect(Collectors
	 * .groupingBy(Function .identity(),Collectors .counting())));
	 */

}



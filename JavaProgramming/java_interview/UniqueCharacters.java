package java_interview;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class UniqueCharacters {
	public static void main(String[] args) {
		String s = "sanjeev";
		List<Character> uch = s.chars() // IntStream
				.mapToObj(c -> (char) c) // Stream<Character>
				.collect(Collectors.groupingBy(Function.identity(), Collectors.counting())) // Map<Character, Long>
				.entrySet() // Set<Map.Entry<Character, Long>>
				.stream() // Stream<Map.Entry<Character, Long>>
				.filter(entry -> entry.getValue() == 1) // Stream<Map.Entry<Character, Long>> (filtered)
				.map(Map.Entry::getKey) // Stream<Character> (extracting keys of filtered entries)
				.collect(Collectors.toList()); // List<Character>

		System.out.println(uch);
	}
}
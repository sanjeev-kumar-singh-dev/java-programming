package java_interview;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class MaxLengthofWord {

	public static void main(String[] args) {
		List<String> words = Arrays.asList("apple", "banana", "cherry", "date", "elderberry");

		// Find the maximum word length
		Optional<Integer> maxLength = words.stream().map(String::length) // Map each word to its length
				.max(Integer::compareTo); // Find the maximum length

		// Print the result
		maxLength.ifPresent(length -> System.out.println("Maximum word length: " + length));

	}

}

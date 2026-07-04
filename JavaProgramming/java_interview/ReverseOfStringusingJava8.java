package java_interview;

import java.util.stream.Collectors;

public class ReverseOfStringusingJava8 {

	public static void main(String[] args) {
		String input = "Hello java world";

		String reversed = input
				.chars()
				.mapToObj(c -> String.valueOf((char) c))
				.collect(Collectors.joining(""));
		System.out.println("Reversed the string using java 8:::->>>);"+reversed);
	}
}

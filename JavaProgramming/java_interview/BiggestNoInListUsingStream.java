package java_interview;

import java.util.Arrays;
import java.util.List;

public class BiggestNoInListUsingStream {

	public static void main(String[] args) {

		// int number[]= {};
		/*
		 * List<Integer> number = Arrays.asList(12, 34, 21, 10, 22, 43, 55, 23);
		 * number.stream().filter(number -> number > 50).forEach(System.out::println);
		 */
		
		 List<Integer> numbers = Arrays.asList(10, 50, 75, 30, 60, 90, 45, 120);

	        // Using the Stream API to filter and print numbers greater than 50
	        numbers.stream()
	               .filter(number -> number > 50) // Filtering numbers greater than 50
	               .forEach(System.out::println); // Printing each number
	}
}

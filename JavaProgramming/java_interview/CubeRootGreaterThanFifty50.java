package java_interview;

import java.util.Arrays;
import java.util.List;

public class CubeRootGreaterThanFifty50 {
	//
	
	  public static void main(String[] args) {
	        // List of numbers
	        List<Integer> numbers = Arrays.asList(10, 50, 75, 30, 60, 90, 45, 120);

	        // Using Stream API to filter numbers greater than 50, then calculate and print their cube roots
	        numbers.stream()
	               .filter(number -> number > 50) // Filter numbers greater than 50
	               .map(Math::cbrt)                // Calculate the cube root of each number
	               .forEach(result ->
	               System.out.println("Cube root: " + result)); // Print the cube root
	    }
}

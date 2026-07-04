package basic;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class TestExample1 {

	/*
	 * //-------------------------------
	 * 
	 * Q..Input: Int[] in = {11, 22, 33, 44}
	 * 
	 * To sort the array and display the output as below using Java8 Streams
	 * 
	 * Output: {44, 11, 33, 22}
	 */

	public static void main(String[] args) {
		// Input array
		Integer[] in = { 11, 22, 33, 44 };
		
		// convert array to list ,sort in descending order ,and then collect to a list.
		List<Integer> sortedList = Arrays
				.stream(in)
				.sorted((a, b) -> b - a)// sort in descending order
				.collect(Collectors.toList());
		// print the output as required
		System.out.println(sortedList);
	}

}

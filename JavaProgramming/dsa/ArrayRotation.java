package dsa;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class ArrayRotation {

	public static void main(String[] args) {
		Integer[] array = { 1, 2, 3, 4, 5 };
		int k = 2;

		System.out.println("Original array: " + Arrays.toString(array));

		Integer[] rotatedArray = rotateArrayUsingCollections(array, k);

		System.out.println("Rotated array: " + Arrays.toString(rotatedArray));
	}

	public static Integer[] rotateArrayUsingCollections(Integer[] array, int k) {
		if (array == null || array.length == 0) {
			return array;
		}

		// Convert array to List
		List<Integer> list = Arrays.stream(array).collect(Collectors.toList());

		// Handle rotation count
		k = k % array.length;
		if (k < 0) {
			k += array.length;
		}

		// Rotate the list
		Collections.rotate(list, k);

		// Convert back to array
		return list.toArray(new Integer[0]);
	}
}
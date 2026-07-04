package java_interview;

import java.util.Arrays;

public class BinaryArraySortAskedInIRis {

	public static void main(String[] args) {
		int[] input = { 1, 0, 0, 1, 0, 1, 1, 0, 1 };
		int[] output = sortBinaryArray(input);
		
		System.out.println(Arrays.toString(output));

	}

	public static int[] sortBinaryArray(int[] arr) {
		int countOnes = 0;

		// count no of 1s
		for (int num : arr) {
			if (num == 1) {
				countOnes++;
			}
		}

		// Fill with 1s first ,then 0s
		for (int i = 0; i < arr.length; i++) {
			arr[i] = (i < countOnes) ? 1 : 0;
		}
		
		return arr;
	}

}

package dsa;

import java.util.Arrays;

public class SmallElementInArray01 {

	// function to return kth small element in the array
	public static int kthSmallestNum(Integer[] arr, int k) {
		// sort the given array
		Arrays.sort(arr);
		// Return the kth element in the sorted array
		return arr[k - 1];
	}

	public static void main(String[] args) {
		Integer arr[] = new Integer[] { 12, 3, 5, 7, 9 };

		int K = 1;
		// Function call
		System.out.println("Kth small element in the array::" +kthSmallestNum( arr, K));
	}
}

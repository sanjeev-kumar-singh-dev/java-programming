package dsa;

public class FindAPairWithTheGivenSumInArray {

	/*
	 * Input: nums = [8, 7, 2, 5, 3, 1]
	 * 
	 * target = 10
	 * 
	 * Output:
	 * 
	 * Pair found (8, 2)
	 * 
	 * orPair found (7, 3)
	 * 
	 * Input:
	 * 
	 * nums = [5, 2, 6, 8, 1, 9]
	 * 
	 * target = 12
	 * 
	 * Output: Pair not found
	 * 
	 */
	// naive method to find a pair in an array with a given sum
	public static void findPair(int nums[], int target) {

		// consider each element except the last
		for (int i = 0; i < nums.length - 1; i++) {
			// start from the i'th element untill the last element
			for (int j = i + 1; j < nums.length; j++) {
				// if desired sum is found,print it.
				if (nums[i] + nums[j] == target) {
					System.out.printf("pair found (%d,%d)", nums[i], nums[j]);
					return;
				}
			}
		}
		// we reach here if pair is not found ...
		System.out.println("Pair is not found .....");
	}

	//
	public static void main(String[] args) {
		int[] nums = { 8, 7, 2, 5, 3, 1 };
		int target = 10;
		findPair(nums, target);
	}

}

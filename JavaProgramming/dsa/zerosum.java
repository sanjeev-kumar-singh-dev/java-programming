package dsa;

import java.util.HashSet;
import java.util.Set;

public class zerosum {
	//input :{3,4,-7,3,1,3,1,-4,-2,-2}
	//0/P:SUBARRAY WITH  zero-sum exist
	//
	// The subarrays with a sum of 0 are:
	//{ 3, 4, -7 }{ 4, -7, 3 }
	//{ -7, 3, 1, 3 }
	//{ 3, 1, -4 }
	//{ 3, 1, 3, 1, -4, -2, -2 }
	//{ 3, 4, -7, 3, 1, 3, 1, -4, -2, -2 }
	
	//function to check if subarray with zero-sum is present in given array or not 
	public static boolean hasZeroSumSubArray(int[] nums) {
		// create an empty set to store the sum of element of each sub array 'nums[0...i]',where '0<=<nums.length
		//
		
		Set<Integer> set=new HashSet<>();
		
		//insert zero into the set to handle the case when subarray with 
		//zero -sum starts from index 0
		
		set.add(0);
		
		int sum=0;
		//travrse the given array
		for(int value:nums) {
			//sum of elements so far
			sum+=value;
			//if the sum is seen before ,we have found a sub array with zero-sum
			if(set.contains(sum)) {
				return true;
				
			}
			
			//insert sum so far into the set
			set.add(sum);
		}
		 // we reach here when no subarray with zero-sum exists
		return false;
		
	}
public static void main(String[] args) {
	
	int nums[]= { 4, -6, 3, -1, 4, 2, 7};
	if(hasZeroSumSubArray(nums)) {
		System.out.println("subarray exist");
	}   else {
        System.out.println("Subarray does not exist");
    }
	
}
	
}

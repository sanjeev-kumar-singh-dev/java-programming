package dsa;

public class FindTheDuplicateElementinaLimitedRangeArray {

	/*Given a limited range array of size n containing elements
	 *  between 1 and n-1 with one element repeating, 
	 *  find the duplicate number in it 
	 *  without using any extra space.

For example,

Input:  { 1, 2, 3, 4, 4 }

Output: The duplicate element is 4  

Input:  { 1, 2, 3, 4, 2 }

Output: The duplicate element is 2

*/
	//Function to find duplicate element in limited array.
	public static int findDuplicate(int nums[]) {
		
		//create a visited array of size 'n+1'
		//we can also use a map instead of a visited array
		 boolean visited[] =new boolean[nums.length+1];
		 
		 //mark  each array element as visited and return it if seen before
		 for(int value:nums) {
			 //if the element is seen before 
			 if(visited[value]) {
				 return value;
			 }
			 
			 //mark element as visited
			 visited[value]=true;
		 }
		 //no dublicate found
		return -1;
		
		
	}	
	
	
	public static void main(String[] args) {
		 // input array contains `n` numbers between 1 and `n-1`
        // with one duplicate, where `n` is the array's length
        int[] nums = { 1, 2, 3, 4, 4 };
 
        System.out.println("The duplicate element is " + findDuplicate(nums));
    }
	

}

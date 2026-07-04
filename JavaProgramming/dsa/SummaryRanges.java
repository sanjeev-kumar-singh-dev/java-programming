package dsa;
import java.util.ArrayList;
import java.util.List;

public class SummaryRanges {
    public static List<String> summaryRanges(int[] nums) {
        List<String> ranges = new ArrayList<>();
        
        if (nums == null || nums.length == 0) {
            return ranges; // Return empty list if input is null or empty
        }
        
        int start = nums[0]; // Initialize the start of the range
        
        for (int i = 1; i <= nums.length; i++) {
            // Check if current number is not consecutive or if we reached the end of the array
            if (i == nums.length || nums[i] != nums[i - 1] + 1) {
                if (start == nums[i - 1]) {
                    // Single number range, just add the number
                    ranges.add(String.valueOf(start));
                } else {
                    // Range with more than one number
                    ranges.add(start + "->" + nums[i - 1]);
                }
                // Update start for the next range
                if (i < nums.length) {
                    start = nums[i];
                }
            }
        }
        
        return ranges;
    }

    public static void main(String[] args) {
        int[] nums = {0, 1, 2, 4, 5, 7};
        List<String> result = summaryRanges(nums);
        
        System.out.println(result); // Output: [0->2, 4->5, 7]
    }
}

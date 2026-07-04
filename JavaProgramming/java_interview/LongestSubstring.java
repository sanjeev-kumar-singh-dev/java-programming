package java_interview;
import java.util.HashSet;

public class LongestSubstring {
    public static void main(String[] args) {
        String s = "abcabcbb";
        System.out.println("Length of the longest substring without repeating characters: "
        + lengthOfLongestSubstring(s));
    }

    public static int lengthOfLongestSubstring(String s) {
        // Set to store characters in the current window
        HashSet<Character> set = new HashSet<>();
        int maxLength = 0;
        int left = 0;

        // Iterate through the string with the right pointer
        for (int right = 0; right < s.length(); right++) {
            // If the character is in the set, move the left pointer to remove duplicates
            while (set.contains(s.charAt(right))) {
                set.remove(s.charAt(left));
                left++;
            }
            
            // Add the current character to the set
            set.add(s.charAt(right));
            
            // Update the max length if needed
            maxLength = Math.max(maxLength, right - left + 1);
        }
        
        return maxLength;
    }
}

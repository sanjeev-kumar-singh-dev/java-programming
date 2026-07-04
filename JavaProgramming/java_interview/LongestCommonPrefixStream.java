package java_interview;
import java.util.Arrays;

public class LongestCommonPrefixStream {
    public static void main(String[] args) {
        String[] input1 = {"flower", "flow", "flight"};
        String[] input2 = {"dog", "racecar", "car"};

        System.out.println("Output 1: " + findLongestCommonPrefix(input1)); // Output: fl
        System.out.println("Output 2: " + findLongestCommonPrefix(input2)); // Output: (empty string)
    }

    public static String findLongestCommonPrefix(String[] strs) {
        if (strs == null || strs.length == 0) return "";

        return Arrays.stream(strs)
                .reduce((s1, s2) -> {
                    int i = 0;
                    while (i < s1.length() && i < s2.length() 
                    		&& s1.charAt(i) == s2.charAt(i)) {
                        i++;
                    }
                    return s1.substring(0, i);
                })
                .orElse("");
    }
}

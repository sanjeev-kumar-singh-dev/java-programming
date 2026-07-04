package java_interview;
import java.util.ArrayList;
import java.util.List;

public class MissingRanges {
    public static List<String> findMissingRanges(int[] nums) {
        List<String> missingRanges = new ArrayList<>();
        int start = Integer.MIN_VALUE;

        for (int num : nums) {
            if (num - start > 1) {
                missingRanges.add(rangeToString(start + 1, num - 1));
            }
            start = num;
        }

        if (start != Integer.MAX_VALUE) {
            missingRanges.add(rangeToString(start + 1, Integer.MAX_VALUE));
        }

        return missingRanges;
    }

    private static String rangeToString(int start, int end) {
        if (start == end) {
            return String.valueOf(start);
        } else {
            return start + "->" + end;
        }
    }

    public static void main(String[] args) {
        int[] nums = {0, 1, 2, 4, 5, 7};
        List<String> missingRanges = findMissingRanges(nums);
        System.out.println(missingRanges);
    }
}
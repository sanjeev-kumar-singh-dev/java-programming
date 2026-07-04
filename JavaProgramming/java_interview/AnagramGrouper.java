package java_interview;
import java.util.*;
import java.util.stream.*;
//asked in hsbc l1 
public class AnagramGrouper {
    public static void main(String[] args) {
  String[] inputArray = { "abcd", "java", "dcba",
		  "ajav", "xyz", "epam", "pame", "aepm" };

        Map<String, List<String>> grouped = Arrays.stream(inputArray)
            .collect(Collectors.groupingBy(
                str -> str.chars()
                          .sorted()
                          .mapToObj(c -> String.valueOf((char) c))
                          .collect(Collectors.joining())
            ));

        // Print only groups that have more than 1 anagram
        grouped.values().stream()
            .filter(group -> group.size() > 1)
            .forEach(group -> System.out.println(group));
    }
}

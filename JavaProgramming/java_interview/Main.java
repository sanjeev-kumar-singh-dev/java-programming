package java_interview;
import java.util.*;

public class Main {
    public static void main(String[] args) {
    	
        // Create a map with sample values
        Map<Integer, Integer> map = new HashMap<>();
        map.put(1, 5);
        map.put(2, 7);
        map.put(3, 5);

        // Target value to find keys for
        int targetValue = 5;

        // List to store the keys corresponding to the target value
        List<Integer> keys = new ArrayList<>();

        // Iterate over the entries of the map
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            if (entry.getValue() == targetValue) {
                keys.add(entry.getKey());  // Add the key to the list if the value matches
            }
        }

        // Output the result
        System.out.println("Keys for value " + targetValue + ": " + keys);
    }
}

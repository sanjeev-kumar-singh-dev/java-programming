package java_interview;
import java.util.Arrays;
import java.util.List;
import java.util.Comparator;

public class WordLengthPrinter {
    public static void main(String[] args) {
        // Sample list of words
        List<String> words = Arrays.asList("apple", "banana", "cherry", "date", "fig");

        // Print each word and its length, sorted by word length
        words.stream()
             .sorted(Comparator.comparingInt(String::length)) // Sort words by their lengths
             .forEach(word -> System.out.println(word + " -> " + word.length()));

        // Print the word with the maximum length
        words.stream()
             .max(Comparator.comparingInt(String::length)) // Find the word with the maximum length
             .ifPresent(maxWord -> System.out.println("\nLongest word: " + maxWord + " -> " + maxWord.length()));
    }
}

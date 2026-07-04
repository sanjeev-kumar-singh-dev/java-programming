package basic;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/*
In programming, particularly in functional programming and data processing 
libraries like Java Streams, flatMap is a method used to:

Transform and flatten a structure of nested elements into a
 single stream or collection.

More formally:
flatMap takes a function that returns a stream (or collection) for 
each element, and then flattens those into one single stream.
*/
public class FlatMapEx01 {
	
	public static void main(String[] args) {
		List<String> words=Arrays.asList("hello world");
		List<String> letters=words
				.stream().
				flatMap(word->Arrays
						.stream(word
								.split("")))
				.collect(Collectors
						.toList());
				
	}
	

}

package basic;

import java.util.stream.Stream;

public class FibnocciSeriesEx {

	public static void main(String[] args ) {
		//Generate Fibonacci series using java 8 streams
		Stream
		.iterate(
				new int[] {0,1 }, 
				
				fib -> new int[] { fib[1],
						
						fib[0] + fib[1] }).limit(10)
				.mapToInt(fib -> fib[0]).forEach(System.out::println);

	}
}
///

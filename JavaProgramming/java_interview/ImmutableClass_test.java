package java_interview;

import java.util.Arrays;
import java.util.List;

public class ImmutableClass_test {
	public static void main(String[] args) {
		List<String> initialList = Arrays.asList("one", "two", "three", "four");
		ImmutableClass immutable = new ImmutableClass(initialList);
		// modifying the initial list

		try {
			immutable.getStrings().add("five");

		} catch (UnsupportedOperationException usoe) {
			System.out.println("can not modify the immutable list::--->");
		}

		// modifying the initial list doesnot affect the immutable class
		initialList.set(0, "modified");
		
		
		System.out.println("Immutable list after external modification:  "    + immutable.getStrings());
	}

}

package java_interview;

import java.util.ArrayList;
import java.util.List;

public class ImmutabeTest {

	public static void main(String[] args) {
		List<String> hobbies = new ArrayList<>();
		hobbies.add("reading");
		hobbies.add("running");

		ImmutableClassInJava person = new ImmutableClassInJava("Sanjeev Kumar", 34, hobbies);
		System.out.println(person.getHobbies());
		System.out.println(person.getHobbies());

		// Attempt to modify hobbies list
		hobbies.add("singing");
		System.out.println(person.getHobbies());

	}
}

package java_interview;

//question asked in ascendion
// Write a program to display those starting with
// A and having length of 3 characters in Java 8.
public class Exm1 {

	public static void main(String[] args) {


		String s[] = { "AB", "ABC", "BC", "BCD", "AAA", "BBB" };

		for (String str : s) {
			if (str.charAt(0) == 'A') {
				System.out.println(str);
			}
		}

	}
}

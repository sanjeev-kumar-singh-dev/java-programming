package java_interview;

public class ReverseOfStringNormal {

	public static void main(String[] args) {
		// 1 .Take the string variable
		String string = "Dream big";

		// 2 .Stores of the reverse of given string
		String reversedStr = "";

		// 3 .iterate through the string from last and add each character to variable
		// reversedStr
		for (int i = string.length() - 1; i >= 0; i--) {
			reversedStr = reversedStr + string.charAt(i);

		}

		 System.out.println("Original String::" + string);
		// Display the reverse of given string
		System.out.println("Reverse of given string:" + reversedStr);

	}

}

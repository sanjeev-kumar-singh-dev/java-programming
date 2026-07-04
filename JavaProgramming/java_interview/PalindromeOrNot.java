package java_interview;

public class PalindromeOrNot {

	public static boolean palindromeOrNot(int number) {
		
		int original = number;
		int reversed = 0;

		while (number > 0) {
			int digit = number % 10;
			reversed = reversed * 10 + digit;
			number /= 10;
		}
		return original == reversed;
	}

	public static void main(String[] args) {
		System.out.println(palindromeOrNot(121));
	}

}

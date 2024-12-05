package java_interview;

public class RepeatedCharacter {
	public static void main(String[] args) {

		String string1 = "Great respnsibility";
		int count;

		// convert given string into character array
		char string[] = string1.toCharArray();

		System.out.println("duplicte character in given string::::");

		// counts eact character present in the string

		for (int i = 0; i < string.length; i++) {
			count = 1;
			for (int j = i + 1; j < string.length; j++) {

				if (string[i] == string[j] && string[i] != ' ') {
					count++;
					string[j] = '0';

				}

			}

			// set string [j] to 0 to avoid printing visited character

			if (count > 1 && string[i] != '0') {
				System.out.print(string[i]+" - ");

			}
		}
	}

}

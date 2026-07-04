package java_interview;

public class FrequencyOfCharacter {

	public static void main(String[] args) {

		String str = "success";

		int[] freq = new int[str.length()];

		int i, j;

		// converts given string into character array
		char string[] = str.toCharArray();
		for (i = 0; i < str.length(); i++) {
			freq[i] = 1;
			for (j = i + 1; j < str.length(); j++) {
				if (string[i] == string[j]) {
					freq[i]++;

					// Set string[j] to 0 to avoid printing visited character
					string[j] = '0';

				}

			}

		}

		// Display the each character and their corresponding frequency
		System.out.println("Character and their corresponding frequency");
		for (i = 0; i < freq.length; i++) {
			if (string[i] != ' ' && string[i] != '0') {
				System.out.println(string[i] + "-" + freq[i]);
			}
		}
	}

}

package basic;

public class StringReverseProgram {

	public static void main(String[] args) {
		String str = "123";
		System.out.println(revString(str));

	}

	public static String revString(String in) {
		if (in == null)
			throw new IllegalArgumentException("Null is not allowed valid input:::");

		StringBuilder out = new StringBuilder();
		char[] ch = in.toCharArray();
		for (int i = ch.length - 1; i >= 0; i--)
			out.append(ch[i]);

		return out.toString();

	}
}

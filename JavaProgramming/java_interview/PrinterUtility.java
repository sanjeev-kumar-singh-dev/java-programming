package java_interview;

public class PrinterUtility {

	private static PrinterUtility instance = null;

	private PrinterUtility() {
		System.out.println("---private constructor");
	}

	public static final PrinterUtility getInstance() {

		if (instance == null) {
			instance = new PrinterUtility();
		}
		return instance;
	}

}

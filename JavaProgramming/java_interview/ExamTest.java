package java_interview;

public class ExamTest {

	public static void main(String[] args) {
		try {
			System.out.println("Try ");
			throw new RuntimeException();
		} catch (Exception e) {
			System.out.print("Catch ");
			System.exit(1);
		} finally {
			System.out.print("Finally");
		}

	}
}
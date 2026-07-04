package java_interview;

import java.util.HashSet;

public class UniqueCharEx {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		HashSet s = new HashSet();
		for (int i = 0; i < 5; i++) {

			for (int j = 0; j < i; j++) {

				System.out.print("*");

			}

			for (int k = i; k < i; k--) {
				System.out.println(" ");
			}

		}

	}

}

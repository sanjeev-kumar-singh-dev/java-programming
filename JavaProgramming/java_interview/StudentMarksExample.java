package java_interview;

import java.util.HashMap;
import java.util.Map;

public class StudentMarksExample {
	
	public static void main(String[] args) {
		
		// Create the main studentMap
		Map<Integer, Map<String, Integer>> studentMap = new HashMap<>();

		// Insert student 101
		Map<String, Integer> marks101 = new HashMap<>();
		marks101.put("Maths", 80);
		marks101.put("Physics", 90);
		marks101.put("Chemistry", 85);
		studentMap.put(101, marks101);

		// Insert student 102
		Map<String, Integer> marks102 = new HashMap<>();
		marks102.put("Maths", 70);
		marks102.put("Physics", 75);
		marks102.put("Chemistry", 80);
		studentMap.put(102, marks102);

		// Insert student 103
		Map<String, Integer> marks103 = new HashMap<>();
		marks103.put("Maths", 95);
		marks103.put("Physics", 85);
		marks103.put("Chemistry", 90);
		studentMap.put(103, marks103);

		// Now retrieve and print
		for (Map.Entry<Integer, Map<String, Integer>> studentEntry : studentMap.entrySet()) {
			Integer studentId = studentEntry.getKey();
			Map<String, Integer> subjects = studentEntry.getValue();
			int totalScore = 0;

			System.out.println("Student ID: " + studentId);
			for (Map.Entry<String, Integer> subjectEntry : subjects.entrySet()) {
				String subject = subjectEntry.getKey();
				Integer marks = subjectEntry.getValue();
				totalScore += marks;
				System.out.println("  " + subject + ": " + marks);
			}
			System.out.println("  Total Score: " + totalScore);
			System.out.println();
		}
	}
}

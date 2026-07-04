package java_interview;

import java.util.Arrays;

public class MinNoInStreamapi {
public static void main(String[] args) {
	int numbers[]= {10,2,5,3,5,8,9,90};
	
	int min=Arrays.stream(numbers).min().getAsInt();
	System.out.println(min);
}
}

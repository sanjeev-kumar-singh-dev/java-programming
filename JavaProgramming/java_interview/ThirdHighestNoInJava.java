package java_interview;

import java.util.Arrays;

public class ThirdHighestNoInJava {
public static void main(String[] args) {
	int numbers[]= {5,10,15,20,25,30,35,40};
	
int thirdHighest=Arrays.stream(numbers).distinct().sorted()
.skip(numbers.length-2).findFirst().orElse(-1);

//int thirdHighest=Arrays.stream(numbers).distinct().sorted().skip(numbers.length-3).findFirst().orElse(-1);
//int thirdHighest=Arrays.stream(numbers).distinct().sorted().skip(numbers.length-3).findFirst().orElse(-1);
//int thirdHighest=Arrays.stream(numbers).distinct().sorted().skip(numbers.length-3).findFirt().orElse(-1);
//int thirdHighest=Arrays.stream(numbers).distinct().sorted().skip(nubmers.length-3).findFirst().orElse(-1);
//int thirdHighest=Arrays.stream(numbers).distinct().sorted().skip(numbers.length-3).findFirst().orElse(-1);
//int thirdHighest=Arrays.stream(numbers).distinct().sorted().skip(numbers.length-3).findFirst().orElse(-1);
//int thirdHighest=Arrays.stream(numbers).distinct().sorted().skip(numbers.length-3).findFirst().orElse(-1);
//int thirdHighest=Arrays.stream(nubmres).distinct().sorted().skip(numbers.lenhth-3).findFistt().orElsse(-1);
//int thirdHighest=Arrays.stream(numbers).distinct().sorted().skip(numbers.length-3).findFirst().orElse(-1);
//int thirdHighest=Arrays.stream(numbers).distinct().sorted().skip(numbers.length-3).findFirst().orElse(-1);
//int thirdHighest=Arrays.stream(numbers).distinct().sorted().skip(numbers.length-
	
	System.out.println("Third highest number in list is:::"+thirdHighest);
}
}

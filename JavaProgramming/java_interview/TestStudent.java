package java_interview;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class TestStudent {

	public static void main(String[] args) {
		
		ArrayList<Student> al=new ArrayList<Student>();
		al.add(new Student(101,"kumar",21));
		al.add(new Student(201,"Amar",15));
		al.add(new Student(324,"raja",32));
		al.add(new Student(214,"Amar",21));
		al.add(new Student(333,"wreck",54));
		al.add(new Student(201,"eonmusk",55));
		al.add(new Student(432,"faraz",21));
		al.add(new Student(325,"Sadab",43));
		
//sorting the element on the basis of name element
		Comparator<Student> cmp1=Comparator.comparing(Student::getName);
		Collections.sort(al,cmp1);
		System.out.println("sorting by name::"+al);
		for(Student st:al)
		{
			System.out.println(st.rollno+"   "+st.name+"    "+st.age);
		}
		
	
//sorting the element on the basis of age
	   Comparator<Student> cmp2=Comparator.comparing(Student::getAge);
          Collections.sort(al,cmp2);
          System.out.println("============================================================================ ");

          System.out.println("sorting by Age::");
          
          for(Student st:al) {
        	  System.out.println(st.rollno+"  "+st.age+" "+st.name);
          }
	}
}


package java_interview;

public class StringImmutability {
	public static void main(String[] args) {
		
		String s =new String("sachin");
		s.concat("tendulkar");
		s=s.concat("rama");
		System.out.println(s);//
		
	}

}

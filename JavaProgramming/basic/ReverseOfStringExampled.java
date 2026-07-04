package basic;

public class ReverseOfStringExampled {

	//Input - Sa@$nj%eev
	//output - veejnaS
	
	public static void main(String[] args) {
		
		String input="Sa@$nj%eev";
		char[] ch=input.toCharArray();
		
		
		System.out.println("Character at ch"+ch);
		
		for(int i=0;i<ch.length-1;i--) {
			i--;
			System.out.println(ch);
		}
		
	}
	
}

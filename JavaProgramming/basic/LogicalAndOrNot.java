package basic;

public class LogicalAndOrNot {

	public static void main(String[] args) {
		int temp=0;
		if(temp>30) {
			System.out.println("it is hot out side");
		}else if(temp>=20&&temp<=30) {
			System.out.println("It is warm outside");
		}else {
			System.out.println("It is cold outside");
		}
	}
}

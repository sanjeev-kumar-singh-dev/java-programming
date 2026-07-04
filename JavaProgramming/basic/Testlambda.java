package basic;

public class Testlambda  {
	public static void main(String[] args) {
		MyIntf ml=(i,j)->i*j;
		
		System.out.println("Multiplication of the result::"+ml.multiply(6, 7));
	}
	
	
	
}

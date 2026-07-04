package dsa;

public class Exampl12 {

	public void add(Integer a, Integer b) {
     System.out.println(a+b);
	}

	public void add(int a, int b) {
		   System.out.println(a+b);
	}
	

	public static void method(double d)
    {
        System.out.println(
            "Automatic Type Promoted to Double-" + d);
    }

    // A method that accept integer as parameter
    public static void method(int i)
    {
        System.out.println(
            "Automatic Type Promoted to Integer-" + i);
    }
   
   
    // A method that accept object as parameter
    public static void method(Object o)
    {
        System.out.println("Object method called");
    }

	public static void main(String[] args) {
		
		 // Declaring and initializing primitive types
        byte b = 42;
        char c = 'a';
        short s = 1024;
        int i = 50000;
        float f = 5.67f;
        double d = .1234;
 
        // The Expression
        double result = (f * b) + (i / c) - (d * s);
 
        // Printing the result obtained after
        // all the promotions are done
        System.out.println("result = " + result);
		
		
		
		
		
		
		 // method call with char as parameter
        method('a');
       
        // method call with int as parameter
        method(2);
       
        // method call with float as parameter
        method(2.0f);
       
        // method call with a string as parameter
        method("Geeks for Geeks");
		Exampl12 ex = new Exampl12();
		method(2);
		ex.add(10, 10);
		ex.add(12, 6);

		System.out.println("Returning of value of a+b is::" +ex);
	}
}
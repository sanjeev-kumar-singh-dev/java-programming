package java_8_9_11_17_21_25_features;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class streamEx {
   static int a;
	
	public static void main(String[] args) {
		
		int p=0;
		 
		int a=10;
		//byte b=a;//Type mismatch: cannot convert from int to byte
		byte b=(byte)a;
		
		//boolean bo=a;//Type mismatch: cannot convert from int to boolean
	 //	boolean bo=(boolean)a;//Cannot cast from int to boolean
		
	//	boolean bo=(byte)a; //Type mismatch: cannot convert from byte to boolean
	//	byte b=(short)a;  //Type mismatch: cannot convert from short to byte
	  short s=(byte)a;	
	//	byte bb=(short)(byte)a;//Type mismatch: cannot convert from short to byte
	  byte bb=(byte)(short)a;
	  int aa=254;
	  byte b1=(byte)a;
	  short ss=(short)a;
	  short s2=(short)(byte)a;
	  
	  System.out.println("----------------------------------------------------");
	  System.out.println(p);//0
	  System.out.println(a);//10
	  System.out.println(b);//10
	  System.out.println(bb);//254
	  System.out.println(aa);//10
	  System.out.println(b1);//10
	  System.out.println(ss);//10
	  System.out.println(s2);//10

	  
		System.out.println(a);//0
		System.out.println(p);
		

		  System.out.println("----------------------------------------------------");
		
		// java 8 features: lambda expression,stream api,optional classes,

		
		  
		  
		  List<String> names = Arrays.asList("madan", "mohan", "madhusudan", "krishna", "gopal", "kanhayea", "murlidhar",
				"govind", "venktesh");
		names.stream().filter(n -> n.startsWith("m")).forEach(System.out::println);

		Optional<String> name = Optional.ofNullable(null);
		System.out.println(name.orElse("Default Name"));

		/// java 11 features: var in lambda parameters ,New string methods, HTTP CLIENT
		/// API, run java files without compilation,
		// removed java EE & Applets
		String s22 = "hello";
		System.out.println(s22.isBlank());
		System.out.println(s22.isEmpty());
		System.out.println("A\nB\n".lines().count());
		
		// Java 17 : Sealed classes,  Pattern matching for instanceOf ,Record(finalized) ,strong encapsulation of jdk internals.
		
		/*
		 * //java 21 features: virtual thread try (var executor =
		 * Executors.newVirtualThreadPerTaskExecutor()) { executor.submit(() -> {
		 * System.out.println("Running in virtual thread"); }); }
		 */


	}
}

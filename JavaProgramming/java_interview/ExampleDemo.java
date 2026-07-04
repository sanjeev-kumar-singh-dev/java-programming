package java_interview;

import java.util.HashMap;

public class ExampleDemo {

	
	public static void main(String[] args) {
		//How to find all keys for given value in the Map?
		//Ex:- <1,5>,<2,7>,<3,5>. Ex, for value 5, keys are 1 and 3.
		
		/*
		 * HashMap<Integer,Integer> hm=new HashMap<>(); hm.put(1, 5); hm.put(2, 7);
		 * hm.put(3, 5);
		 */
		public void method() throws Exception{
	        Integer a = 20, b = 10;
	        Integer c = 200, d = 100;
	        try{
	           System.out.println("block 1");
	            if(a>b)
	                throw new Exception();

	           System.out.println("block 2");
	        }catch(Exception e){
	        }

	        try{
	           System.out.println("block 3");
	            if(c>d)
	                throw new Exception();

	          System.out.println("block 4");
	        }catch(Exception e){
	        }
	    }
		
	}
}

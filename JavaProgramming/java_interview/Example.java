package java_interview;

import java.util.ArrayList;
import java.util.stream.Stream;

public class Example {

	
	public static void main(String[] args) {
		
	
	int arr[]= {4,5,6,1,2,3,10};//10,6,4,2
	
	int count=0;
	for(int i=0;i<arr.length-1;i++) {
		 
	          for(int j=i+1;j<i;j++) {
	        	  
	        	    if(arr[i]==arr[j]) {
	        	    	arr[i]=arr[j+1];
	        	    	arr[j+1]=arr[i];
	        	    }
	          }
	          
	          
		
	}
	
	System.out.println(""+arr);
	
	}
	
}

package java_interview;
public class ReverseString {
    
	public static void main(String[] args) {	
		
        String original = "Java 8";
        
        String reversed = reverseRecursively(original);     
        System.out.println("Reversed: " + reversed);
    } 
	
    private static String reverseRecursively(String str) {
    	
        if (str.isEmpty()) {  	
           
        	return str;        
        }     
        return reverseRecursively(str.substring(1)) + str.charAt(0);
    }
}

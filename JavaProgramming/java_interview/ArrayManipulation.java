package java_interview;
import java.util.Scanner;

public class ArrayManipulation {
    public static void main(String[] args) {
        // Initialize the array
        int array[] = {5, 10, 13, 17, 25};
        
        // Scanner for user input
        Scanner scanner = new Scanner(System.in);
        
        // Ask user for input
        System.out.print("Enter a number to call from the array: ");
        int input = scanner.nextInt();
        
        // Check if the input is in the array
        boolean found = false;
        
        for (int i = 0; i < array.length; i++) {
            if (array[i] == input) {
                found = true;
                // If the input is 9, we change the value to 10
                if (input == 9) {
                    System.out.println("You called 9, so we change it to: " + (input + 1));
                } else {
                    System.out.println("You called: " + input);
                }
                break;
            }
        }
        
        // If the number is not found in the array
        if (!found) {
            System.out.println("The number " + input + " is not in the array.");
        }
        
        scanner.close();
    }
}

package java_interview;
public class ReverseIntArray {
    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40, 50, 60};
        
        System.out.println("Original array:");
        printArray(arr);
        
        reverseArray(arr);
        
        System.out.println("\nReversed array:");
        printArray(arr);
    }
    
    // Reverse the array in-place
    public static void reverseArray(int[] arr) {
        int start = 0;
        int end = arr.length - 1;
        
        while (start < end) {
            // Swap elements at start and end indices
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            
            // Move indices toward the center
            start++;
            end--;
        }
    }
    
    // Utility method to print the array
    public static void printArray(int[] arr) {
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}
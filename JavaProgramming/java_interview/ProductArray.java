package java_interview;
public class ProductArray {
    public static void main(String[] args) {
        int[] inputArray = {2, 4,5, 1, 6};
        int[] outputArray = getProductArray(inputArray);

        // Print the output array
        for (int num : outputArray) {
            System.out.print(num + " ");
        }
    }

    public static int[] getProductArray(int[] arr) {
        int n = arr.length;
        int[] output = new int[n];

        // Step 1: Initialize all elements in the output array to 1
        for (int i = 0; i < n; i++) {
            output[i] = 1;
        }

        // Step 2: Calculate the product of elements to the left of each index
        int leftProduct = 1;
        for (int i = 0; i < n; i++) {
            output[i] *= leftProduct;
            leftProduct *= arr[i];
        }

        // Step 3: Calculate the product of elements to the right of each index
        int rightProduct = 1;
        for (int i = n - 1; i >= 0; i--) {
            output[i] *= rightProduct;
            rightProduct *= arr[i];
        }

        return output;
    }
}

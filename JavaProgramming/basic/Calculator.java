package basic;
import java.util.Scanner;
import java.util.function.BiFunction;

public class Calculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Display menu
        System.out.println("Select an operation:");
        System.out.println("1. Add");
        System.out.println("2. Subtract");
        System.out.println("3. Multiply");
        System.out.println("4. Divide");
        
        // Read user input for operation
        int choice = scanner.nextInt();
        
        // Read user input for numbers
        System.out.print("Enter first number: ");
        double num1 = scanner.nextDouble();
        System.out.print("Enter second number: ");
        double num2 = scanner.nextDouble();
        
        // Define operations as lambda expressions
        BiFunction<Double, Double, Double> add = (a, b) -> a + b;
        BiFunction<Double, Double, Double> subtract = (a, b) -> a - b;
        BiFunction<Double, Double, Double> multiply = (a, b) -> a * b;
        BiFunction<Double, Double, Double> divide = (a, b) -> b != 0 ? a / b : Double.NaN; // Prevent division by zero

        // Perform calculation based on the user choice
        double result = 0;
        switch (choice) {
            case 1:
                result = add.apply(num1, num2);
                break;
            case 2:
                result = subtract.apply(num1, num2);
                break;
            case 3:
                result = multiply.apply(num1, num2);
                break;
            case 4:
                result = divide.apply(num1, num2);
                break;
            default:
                System.out.println("Invalid choice!");
                return;
        }

        // Display the result
        if (choice >= 1 && choice <= 4) {
            System.out.println("Result: " + result);
        } else {
            System.out.println("Invalid operation selected.");
        }
        
        scanner.close();
    }
}

import java.util.Scanner;

public class two_b {
    public static void main(String[] args) {


        Scanner inputReader = new Scanner(System.in);

        // Ask the user for the first number
        System.out.print("Enter the first integer: ");
        int firstNumber = inputReader.nextInt();

        // Ask for the second number
        System.out.print("Enter the second integer: ");
        int secondNumber = inputReader.nextInt();

        // Perform relational checks
        boolean isGreater = firstNumber > secondNumber;
        boolean isLess = firstNumber < secondNumber;
        boolean isEqual = firstNumber == secondNumber;

        // Logical checks
        boolean bothEven = (firstNumber % 2 == 0) && (secondNumber % 2 == 0);
        boolean atLeastOnePositive = (firstNumber > 0) || (secondNumber > 0);

        // Display results in a simple, readable way
        System.out.println("\nResults:");
        System.out.println("First number is greater than second: " + isGreater);
        System.out.println("First number is less than second: " + isLess);
        System.out.println("First number is equal to second: " + isEqual);
        System.out.println("Both numbers are even: " + bothEven);
        System.out.println("At least one number is positive: " + atLeastOnePositive);

        inputReader.close();
    }
}
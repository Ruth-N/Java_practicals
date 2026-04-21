import java.util.Scanner;

public class two_c {
    public static void main(String[] args) {

        // Setting up Scanner to take input from the user
        Scanner inputReader = new Scanner(System.in);

        // Ask the user for a number
        System.out.print("Enter a number: ");
        int userNumber = inputReader.nextInt();

        // Check if the number is even or odd
        boolean isEven = (userNumber % 2 == 0);

        // Check if the number is divisible by 5
        boolean divisibleByFive = (userNumber % 5 == 0);

        // Find remainder when divided by 3
        int remainderWhenDividedByThree = userNumber % 3;

        // Display results
        System.out.println("\nResults:");

        if (isEven) {
            System.out.println("The number is even.");
        } else {
            System.out.println("The number is odd.");
        }

        if (divisibleByFive) {
            System.out.println("The number is divisible by 5.");
        } else {
            System.out.println("The number is not divisible by 5.");
        }

        System.out.println("Remainder when divided by 3: " + remainderWhenDividedByThree);

        inputReader.close();
    }
}
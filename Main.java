import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        // Creating a Scanner object to read input from the keyboard
        Scanner userInput = new Scanner(System.in);

        // Ask for the user's full name
        System.out.print("Enter your full name: ");
        String fullName = userInput.nextLine();  // using nextLine() to capture full name including spaces

        // Ask for the user's age
        System.out.print("Enter your age: ");
        int userAge = userInput.nextInt();  // using nextInt() since age is a whole number

        // Ask for the user's height in meters
        System.out.print("Enter your height in meters (e.g., 1.75): ");
        double userHeight = userInput.nextDouble();  // using nextDouble() for decimal values

        // Displaying a simple welcome message using the collected details
        System.out.println("\nWelcome, " + fullName + "!");
        System.out.println("You are " + userAge + " years old and " + userHeight + " meters tall.");

        // Closing the scanner
        userInput.close();
    }
}
import java.util.Scanner;

public class four_c {
    public static void main(String[] args) {

        Scanner inputReader = new Scanner(System.in);

        int userChoice;

        do {
            // Display menu
            System.out.println("\n=== SIMPLE CALCULATOR ===");
            System.out.println("1. Addition");
            System.out.println("2. Subtraction");
            System.out.println("3. Multiplication");
            System.out.println("4. Division");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            userChoice = inputReader.nextInt();

            if (userChoice >= 1 && userChoice <= 4) {

                System.out.print("Enter first number: ");
                double firstNumber = inputReader.nextDouble();

                System.out.print("Enter second number: ");
                double secondNumber = inputReader.nextDouble();

                double result;

                switch (userChoice) {

                    case 1:
                        result = firstNumber + secondNumber;
                        System.out.println("Result: " + result);
                        break;

                    case 2:
                        result = firstNumber - secondNumber;
                        System.out.println("Result: " + result);
                        break;

                    case 3:
                        result = firstNumber * secondNumber;
                        System.out.println("Result: " + result);
                        break;

                    case 4:
                        if (secondNumber == 0) {
                            System.out.println("Cannot divide by zero.");
                        } else {
                            result = firstNumber / secondNumber;
                            System.out.println("Result: " + result);
                        }
                        break;
                }

            }
            else if (userChoice == 5) {
                System.out.println("Exiting program...");
            }
            else {
                System.out.println("Invalid choice. Try again.");
            }

        } while (userChoice != 5);

        inputReader.close();
    }
}
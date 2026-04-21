import java.util.Scanner;

public class four_b {
    public static void main(String[] args) {

        Scanner inputReader = new Scanner(System.in);

        // Generate random number between 1 and 50
        int secretNumber = (int) (Math.random() * 50) + 1;

        int userGuess = 0;
        int attemptCounter = 0;

        System.out.println("Guess the number between 1 and 50!");

        // Loop until correct guess
        while (userGuess != secretNumber) {

            System.out.print("Enter your guess: ");
            userGuess = inputReader.nextInt();
            attemptCounter++;

            if (userGuess > secretNumber) {
                System.out.println("Too high");
            }
            else if (userGuess < secretNumber) {
                System.out.println("Too low");
            }
            else {
                System.out.println("Correct!");
            }
        }

        System.out.println("Total attempts: " + attemptCounter);

        inputReader.close();
    }
}
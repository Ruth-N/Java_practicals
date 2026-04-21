import javax.swing.JOptionPane;

public class one_c {
    public static void main(String[] args) {

        // Ask the user to enter the first number
        String firstInput = JOptionPane.showInputDialog("Enter the first number:");

        // Ask for the second number
        String secondInput = JOptionPane.showInputDialog("Enter the second number:");

        // Convert the text inputs into actual integers
        int firstNumber = Integer.parseInt(firstInput);
        int secondNumber = Integer.parseInt(secondInput);

        // Perform basic calculations
        int sum = firstNumber + secondNumber;
        int difference = firstNumber - secondNumber;
        int product = firstNumber * secondNumber;

        // Handle division and avoid crashing when dividing by zero
        String quotientResult;
        if (secondNumber != 0) {
            double quotient = (double) firstNumber / secondNumber; // casting to get decimal result
            quotientResult = String.valueOf(quotient);
        } else {
            quotientResult = "undefined (cannot divide by zero)";
        }

        // Build the result message in a readable way
        String message = "Results:\n"
                + "Sum: " + sum + "\n"
                + "Difference: " + difference + "\n"
                + "Product: " + product + "\n"
                + "Quotient: " + quotientResult;

        // Display everything in one dialog box
        JOptionPane.showMessageDialog(null, message);


        System.exit(0);
    }
}
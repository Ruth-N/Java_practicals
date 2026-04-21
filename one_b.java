import javax.swing.JOptionPane;

public class one_b {
    public static void main(String[] args) {

        // Asks the user for their favorite food using a dialog box
        String favoriteFood = JOptionPane.showInputDialog("What's your favorite food?");

        // Asks the user for their favorite color
        String favoriteColor = JOptionPane.showInputDialog("What's your favorite color?");

        // Build a simple message using the responses
        String message = "Your favorite food is " + favoriteFood +
                " and your favorite color is " + favoriteColor + ".";

        // Display the message in a pop-up dialog
        JOptionPane.showMessageDialog(null, message);


        System.exit(0);
    }
}
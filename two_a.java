import java.util.Scanner;

public class two_a {
    public static void main(String[] args) {

        // Using Scanner to read input from the user
        Scanner userInput = new Scanner(System.in);

        // Ask the user for the radius of the circle
        System.out.print("Enter the radius of the circle: ");
        double radius = userInput.nextDouble();

        // Basic circle calculations
        double diameter = 2 * radius;
        double circumference = 2 * Math.PI * radius;
        double area = Math.PI * Math.pow(radius, 2);

        // Display results formatted to 2 decimal places
        System.out.printf("\nCircle Calculations:\n");
        System.out.printf("Diameter: %.2f\n", diameter);
        System.out.printf("Circumference: %.2f\n", circumference);
        System.out.printf("Area: %.2f\n", area);


        userInput.close();
    }
}
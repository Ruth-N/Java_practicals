import java.util.Scanner;

public class three_b {
    public static void main(String[] args) {

        Scanner inputReader = new Scanner(System.in);

        // Collect employee details
        System.out.print("Enter gender (M/F): ");
        char gender = inputReader.next().charAt(0);

        System.out.print("Enter monthly salary: ");
        double monthlySalary = inputReader.nextDouble();

        double taxRate = 0;

        // Nested decision structure based on gender and salary
        if (gender == 'M' || gender == 'm') {

            if (monthlySalary < 30000) {
                taxRate = 0.10;
            } else {
                taxRate = 0.15;
            }

        } else if (gender == 'F' || gender == 'f') {

            if (monthlySalary < 25000) {
                taxRate = 0.08;
            } else {
                taxRate = 0.12;
            }

        } else {
            System.out.println("Invalid gender input.");
            return;
        }

        // Calculate tax and net salary
        double taxAmount = monthlySalary * taxRate;
        double netSalary = monthlySalary - taxAmount;

        // Display results
        System.out.println("\n--- Salary Breakdown ---");
        System.out.println("Gender: " + gender);
        System.out.println("Salary: " + monthlySalary);
        System.out.println("Tax Amount: " + taxAmount);
        System.out.println("Net Salary: " + netSalary);

        inputReader.close();
    }
}
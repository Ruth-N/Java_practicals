import java.util.Scanner;

public class three_a {
    public static void main(String[] args) {

        // Scanner for user input
        Scanner inputReader = new Scanner(System.in);

        // Ask for student marks
        System.out.print("Enter student marks (0 - 100): ");
        int studentMarks = inputReader.nextInt();

        String grade;
        String remark;

        // Validate marks first
        if (studentMarks < 0 || studentMarks > 100) {
            System.out.println("Invalid marks entered. Please enter a value between 0 and 100.");
        }
        else if (studentMarks >= 70) {
            grade = "A";
            remark = "Excellent";
            System.out.println("Grade: " + grade + " | " + remark);
        }
        else if (studentMarks >= 60) {
            grade = "B";
            remark = "Very Good";
            System.out.println("Grade: " + grade + " | " + remark);
        }
        else if (studentMarks >= 50) {
            grade = "C";
            remark = "Good";
            System.out.println("Grade: " + grade + " | " + remark);
        }
        else if (studentMarks >= 40) {
            grade = "D";
            remark = "Pass";
            System.out.println("Grade: " + grade + " | " + remark);
        }
        else {
            grade = "E";
            remark = "Fail";
            System.out.println("Grade: " + grade + " | " + remark);
        }

        inputReader.close();
    }
}
import java.util.Scanner;

public class five_a {
    public static void main(String[] args) {

        Scanner inputReader = new Scanner(System.in);

        // Array to store marks of 8 students
        int[] studentMarks = new int[8];

        int totalMarks = 0;
        int highestMark;
        int lowestMark;

        int passedStudents = 0;
        int failedStudents = 0;

        // Input marks
        for (int index = 0; index < studentMarks.length; index++) {
            System.out.print("Enter mark for student " + (index + 1) + ": ");
            studentMarks[index] = inputReader.nextInt();
        }

        // Initialize highest and lowest
        highestMark = studentMarks[0];
        lowestMark = studentMarks[0];

        // Process marks
        for (int mark : studentMarks) {

            totalMarks += mark;

            if (mark > highestMark) {
                highestMark = mark;
            }

            if (mark < lowestMark) {
                lowestMark = mark;
            }

            if (mark >= 50) {
                passedStudents++;
            } else {
                failedStudents++;
            }
        }

        double averageMarks = (double) totalMarks / studentMarks.length;

        // Display results
        System.out.println("\n--- Results ---");
        System.out.println("Highest Mark: " + highestMark);
        System.out.println("Lowest Mark: " + lowestMark);
        System.out.println("Total Marks: " + totalMarks);
        System.out.println("Average Marks: " + averageMarks);
        System.out.println("Passed Students: " + passedStudents);
        System.out.println("Failed Students: " + failedStudents);

        // Reverse order display
        System.out.println("\nMarks in reverse order:");
        for (int i = studentMarks.length - 1; i >= 0; i--) {
            System.out.print(studentMarks[i] + " ");
        }

        inputReader.close();
    }
}
import java.util.Scanner;

public class five_b {
    public static void main(String[] args) {

        Scanner inputReader = new Scanner(System.in);

        int[] numbers = {23, 45, 12, 67, 34, 89, 56, 78, 90, 33};

        System.out.print("Enter number to search: ");
        int searchKey = inputReader.nextInt();

        int comparisonCount = 0;
        int foundIndex = -1;

        // Linear search
        for (int i = 0; i < numbers.length; i++) {
            comparisonCount++;

            if (numbers[i] == searchKey) {
                foundIndex = i;
                break;
            }
        }

        // Output results
        if (foundIndex != -1) {
            System.out.println("Element found at index: " + foundIndex);
        } else {
            System.out.println("Element not found");
        }

        System.out.println("Total comparisons made: " + comparisonCount);

        inputReader.close();
    }
}
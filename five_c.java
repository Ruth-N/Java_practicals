import java.util.Scanner;

public class five_c {
    public static void main(String[] args) {

        Scanner inputReader = new Scanner(System.in);

        int[] numbers = new int[6];

        // Input array values
        for (int i = 0; i < numbers.length; i++) {
            System.out.print("Enter number " + (i + 1) + ": ");
            numbers[i] = inputReader.nextInt();
        }

        // Display original array
        System.out.println("\nOriginal array:");
        printArray(numbers);

        // Right shift
        int lastElement = numbers[numbers.length - 1];

        for (int i = numbers.length - 1; i > 0; i--) {
            numbers[i] = numbers[i - 1];
        }
        numbers[0] = lastElement;

        System.out.println("\nAfter right shift:");
        printArray(numbers);

        // Left rotate by 2
        for (int rotate = 0; rotate < 2; rotate++) {
            int firstElement = numbers[0];

            for (int i = 0; i < numbers.length - 1; i++) {
                numbers[i] = numbers[i + 1];
            }

            numbers[numbers.length - 1] = firstElement;
        }

        System.out.println("\nAfter left rotation by 2:");
        printArray(numbers);

        inputReader.close();
    }

    // Helper method to display array
    public static void printArray(int[] array) {
        for (int value : array) {
            System.out.print(value + " ");
        }
        System.out.println();
    }
}
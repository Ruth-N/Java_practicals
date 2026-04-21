public class four_a {
    public static void main(String[] args) {

        int sumOfEvenNumbers = 0;
        int countOfEvenNumbers = 0;

        // Loop through numbers 1 to 100
        for (int currentNumber = 1; currentNumber <= 100; currentNumber++) {

            // Check if number is even
            if (currentNumber % 2 == 0) {
                sumOfEvenNumbers += currentNumber;
                countOfEvenNumbers++;
            }
        }

        // Calculate average
        double averageOfEvenNumbers = (double) sumOfEvenNumbers / countOfEvenNumbers;

        // Display results
        System.out.println("Sum of even numbers: " + sumOfEvenNumbers);
        System.out.println("Count of even numbers: " + countOfEvenNumbers);
        System.out.println("Average of even numbers: " + averageOfEvenNumbers);
    }
}
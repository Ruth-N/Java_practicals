public class four_d {
    public static void main(String[] args) {

        System.out.println("Pattern 1:");

        // Pattern 1: Increasing stars
        for (int row = 1; row <= 5; row++) {
            for (int col = 1; col <= row; col++) {
                System.out.print("*");
            }
            System.out.println();
        }

        System.out.println("\nPattern 2:");

        // Pattern 2: Decreasing stars
        for (int row = 5; row >= 1; row--) {
            for (int col = 1; col <= row; col++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
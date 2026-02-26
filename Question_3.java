import java.util.Scanner;

public class Question_3 {

    // Recursive function to find maximum
    public static int max(int[] A, int n) {

        // Base case: only one element
        if (n == 1) {
            return A[0];
        }

        // Recursive case:
        int maxOfRest = max(A, n - 1);

        if (A[n - 1] > maxOfRest) {
            return A[n - 1];
        } else {
            return maxOfRest;
        }
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter number of elements:");
        int size = scanner.nextInt();

        int[] A = new int[size];

        System.out.println("Enter the elements:");

        for (int i = 0; i < size; i++) {
            A[i] = scanner.nextInt();
        }

        int maximum = max(A, size);

        System.out.println("Maximum value is: " + maximum);
    }
}

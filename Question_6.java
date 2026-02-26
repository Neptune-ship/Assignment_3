import java.util.Scanner;

public class Question_6 {

    public static int sumEven(int[] A, int n) {

        // Base case
        if (n == 0) {
            return 0;
        }

        // Recursive call on first n-1 elements
        int previousSum = sumEven(A, n - 1);

        // If last element is even, add it
        if (A[n - 1] % 2 == 0) {
            return previousSum + A[n - 1];
        } else {
            return previousSum;
        }
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("How many integers?");
        int size = scanner.nextInt();

        int[] A = new int[size];

        System.out.println("Enter the integers:");

        for (int i = 0; i < size; i++) {
            A[i] = scanner.nextInt();
        }

        int result = sumEven(A, size);

        System.out.println("Sum of even numbers: " + result);
    }
}

import java.util.Scanner;

public class Question_4 {

    public static int countDigit(long N, int D) {

        // Base case
        if (N == 0) {
            return 0;
        }

        // Check last digit
        if (N % 10 == D) {
            return 1 + countDigit(N / 10, D);
        } else {
            return countDigit(N / 10, D);
        }
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter an integer N:");
        long N = scanner.nextLong();

        System.out.println("Enter a single digit D:");
        int D = scanner.nextInt();

        int result = countDigit(N, D);

        System.out.println("Digit appears " + result + " times.");
    }
}

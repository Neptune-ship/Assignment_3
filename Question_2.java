import java.util.Scanner;

public class Question_2 {

    public static int countChar(String S, char C) {

        // Base case: empty string
        if (S.length() == 0) {
            return 0;
        }

        // If first character matches
        if (S.charAt(0) == C) {
            return 1 + countChar(S.substring(1), C);
        } 
        else {
            return countChar(S.substring(1), C);
        }
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter a string:");
        String S = scanner.nextLine();

        System.out.println("Enter a character:");
        char C = scanner.next().charAt(0);

        int result = countChar(S, C);

        System.out.println("Number of occurrences: " + result);
    }
}

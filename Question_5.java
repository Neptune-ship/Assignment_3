import java.util.Scanner;

public class Question_5 {

    public static String reverse(String s) {

        // Base case
        if (s.equals("")) {
            return "";
        }

        // Recursive case
        return reverse(s.substring(1)) + s.charAt(0);
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter a string:");
        String s = scanner.nextLine();

        String reversed = reverse(s);

        System.out.println("Reversed string: " + reversed);
    }
}

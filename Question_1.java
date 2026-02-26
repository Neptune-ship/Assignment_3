import java.util.Scanner;

public class Question_1 {

	public static int Count(String s) {
		if (s.equals("")){
			return 0;
		}
		return 1 + Count(s.substring(1));
	}



	public static void main(String[] args){
		Scanner in = new Scanner(System.in);
		System.out.println("Please enter a word");
		String userInput = in.nextLine();
		int length = Count(userInput);
		
		System.out.println("Length of the string " + length);

	}
 }

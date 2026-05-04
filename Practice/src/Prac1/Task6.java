package Prac1;
import java.util.Scanner;

public class Task6 {

	public static void main(String[] args) {

		System.out.println("Enter your string: ");
		
		Scanner scanner = new Scanner(System.in);
		String str = scanner.nextLine();
		
		StringBuilder sb = new StringBuilder(str);
		sb.reverse();
		
		String t = sb.toString();
		
		if(str.equals(t)) {
			System.out.println("It is palindrome");
		} else System.out.println("It is not palindrome");
		
		scanner.close();
	}

}

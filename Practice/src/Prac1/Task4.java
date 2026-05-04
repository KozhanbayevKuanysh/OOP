package Prac1;
import java.util.Scanner;

public class Task4 {

	public static void main(String[] args) {
		//D = b^2 - 4ac
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Enter a, b, c for quadratic equation: ");
		int a = scanner.nextInt();
		int b = scanner.nextInt();
		int c = scanner.nextInt();
		
		int D = b * b - 4 * a * c;
		
		if(D >= 0) {
			System.out.println(D);
		} else System.out.println("Error, D < 0");
		
		scanner.close();
	}
}

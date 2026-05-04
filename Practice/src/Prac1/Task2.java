package Prac1;
import java.util.Scanner;

public class Task2 {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("What's the length of one side?");
		double a = scanner.nextInt();
		
		System.out.println("Area: " + a*a);
		System.out.println("Perimeter: " + 4*a);
		System.out.println("Length of diagonal: " + Math.sqrt(2)*a);
		
		scanner.close();
	}
}

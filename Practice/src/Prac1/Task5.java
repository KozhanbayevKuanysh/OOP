package Prac1;
import java.util.Scanner;

public class Task5 {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);

        System.out.print("Enter initial balance: ");
        double balance = scanner.nextDouble();

        System.out.print("Enter interest rate (%): ");
        double interestRate = scanner.nextDouble();

        double interest = balance * interestRate / 100;

        double newBalance = balance + interest;

        System.out.println("New Balance: " + newBalance + " KZT");

        scanner.close();
	}

}

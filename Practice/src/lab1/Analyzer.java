package lab1;

import java.util.Scanner;

public class Analyzer {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		Data D = new Data();
		
		while (true) {
			System.out.println("Enter the number (Q to quit): ");
			if (scan.hasNext("q") || scan.hasNext("Q")) {
				break;
			}
			
			if(scan.hasNextDouble()) {
				D.add(scan.nextDouble());
			}
			else {
				System.out.println("Error, enter the number");
				scan.next();
			}
		}
		System.out.println("Average is: " + D.avg());
		System.out.println("Maximum is: " + D.maximu());
		
		scan.close();
	}
}

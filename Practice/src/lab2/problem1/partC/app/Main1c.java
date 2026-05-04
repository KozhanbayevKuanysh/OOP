package lab2.problem1.partC.app;

import java.util.HashSet;
import lab2.problem1.partC.model.Laptop;

public class Main1c {
	public static void main(String args[]) {
		HashSet<Laptop> hset = new HashSet<>();
		
		Laptop la1 = new Laptop("ASUS", "ROG", 2024, 16);
		Laptop la2 = new Laptop("Lenovo", "Legion", 2025, 32);
		Laptop la3 = new Laptop("ASUS", "TUF GAMING", 2024, 16);
		Laptop la4 = new Laptop("ASUS", "TUF GAMING", 2024, 16);
		
		hset.add(la1);
		hset.add(la2);
		hset.add(la3);
		hset.add(la4); // la3 == la4
		
		System.out.println(hset.size());
		
		for (Laptop la : hset) {
			System.out.println(la);
		}
		
		
	}
}

package lab2.problem1.partB.app;

import lab2.problem1.partB.model.Book;
import lab2.problem1.partB.model.LibraryItem;

public class Main1b {
	public static void main(String args[]) {
		LibraryItem a = new Book("To Kill a Mockingbird", "Harper Lee", 1960, 281);
		
		System.out.println(a);
	}
}

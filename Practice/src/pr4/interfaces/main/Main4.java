package pr4.interfaces.main;

import java.util.*;
import pr4.interfaces.model.*;
import pr4.interfaces.services.*;

public class Main4 {
	public static void main(String args[]) {
		List<Student> students = new ArrayList<>();

		students.add(new Student("Kuka", 3.2));
		students.add(new Student("Alice", 3.8));
		students.add(new Student("Bob", 2.9));
		
		Collections.sort(students);
		System.out.println("Sorted by GPA:");
		System.out.println(students);

		Collections.sort(students, new NameComparator());
		System.out.println("Sorted by Name:");
		System.out.println(students);
	}
}

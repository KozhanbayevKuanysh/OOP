package lab3.problem4;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Employee e1 = new Employee("Zhake", 5000, new Date(), "INS123");
        Employee e2 = new Employee("Bereke", 6000, new Date(), "INS153");

        Manager m1 = new Manager("Criro", 7000, new Date(), "INS169", 1000);
        m1.addEmployee(e1);
        m1.addEmployee(e2);

        System.out.println(e1);
        System.out.println(m1);

        // Comparable
        System.out.println(e1.compareTo(e2));

        // Comparators
        List<Employee> list = new ArrayList<>();
        list.add(e1);
        list.add(e2);

        Collections.sort(list, new NameComparator());
        System.out.println("Sorted by name: " + list);

        Collections.sort(list, new HireDateComparator());
        System.out.println("Sorted by date: " + list);

        // Cloning
        Manager cloned = m1.clone();
        System.out.println("Cloned manager: " + cloned);
    }
}
package lab3.problem5;

import lab3.problem4.Employee;
import java.util.Date;

public class SortTest {

    public static void main(String[] args) {
        Chocolate[] chocolates = {
                new Chocolate("Twix", 50),
                new Chocolate("Snickers", 60),
                new Chocolate("Mars", 45)
        };

        Sort.bubbleSort(chocolates);
        System.out.println("Chocolates sorted:");
        for (Chocolate c : chocolates) {
            System.out.println(c);
        }

        Time[] times = {
                new Time(10, 30, 0),
                new Time(9, 45, 10),
                new Time(10, 15, 5)
        };

        Sort.mergeSort(times);
        System.out.println("\nTimes sorted:");
        for (Time t : times) {
            System.out.println(t);
        }

        Employee[] employees = {
                new Employee("Miki", 5000, new Date(), "A1"),
                new Employee("Leonardo", 6000, new Date(), "B1"),
                new Employee("Rafaello", 4500, new Date(), "C1")
        };

        Sort.bubbleSort(employees);
        System.out.println("\nEmployees sorted:");
        for (Employee e : employees) {
            System.out.println(e);
        }
    }
}
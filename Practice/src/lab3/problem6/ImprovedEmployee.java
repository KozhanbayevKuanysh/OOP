package lab3.problem6;

import lab2.problem5.model.Employee;

public class ImprovedEmployee extends Employee
        implements Comparable<ImprovedEmployee>, Cloneable, Payable {

    private double salary;

    public ImprovedEmployee(String name, int age, String jobTitle, double salary) {
        super(name, age, jobTitle);
        this.salary = salary;
    }

    public double getSalary() {
        return salary;
    }

    @Override
    public int compareTo(ImprovedEmployee other) {
        return Double.compare(this.salary, other.salary);
    }

    @Override
    public double getPaymentAmount() {
        return salary;
    }

    @Override
    public ImprovedEmployee clone() {
        try {
            return (ImprovedEmployee) super.clone();
        } catch (CloneNotSupportedException e) {
            return null;
        }
    }
}
package lab3.problem4;

import java.util.Vector;

public class Manager extends Employee {
    private Vector<Employee> team;
    private double bonus;

    public Manager(String name, double salary, java.util.Date hireDate,
                   String insuranceNumber, double bonus) {
        super(name, salary, hireDate, insuranceNumber);
        this.bonus = bonus;
        this.team = new Vector<>();
    }

    public void addEmployee(Employee e) {
        team.add(e);
    }

    public double getBonus() {
        return bonus;
    }

    @Override
    public String toString() {
        return super.toString() + ", Bonus: " + bonus + ", Team size: " + team.size();
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        if (!(o instanceof Manager)) return false;

        Manager m = (Manager) o;
        return bonus == m.bonus;
    }

    @Override
    public int compareTo(Employee other) {
        if (other instanceof Manager) {
            Manager m = (Manager) other;
            int salaryCompare = Double.compare(this.getSalary(), m.getSalary());
            if (salaryCompare == 0) {
                return Double.compare(this.bonus, m.bonus);
            }
            return salaryCompare;
        }
        return super.compareTo(other);
    }

    @Override
    public Manager clone() {
        Manager copy = (Manager) super.clone();

        copy.team = new Vector<>();
        for (Employee e : this.team) {
            copy.team.add(e.clone());
        }

        return copy;
    }
}
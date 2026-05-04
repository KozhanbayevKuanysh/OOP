package lab3.problem5;

import java.util.Comparator;
import java.util.Date;
import java.util.Objects;

public class Employee extends Person implements Comparable<Employee>, Cloneable {
    private double annualSalary;
    private Date hireDate;
    private String nationalInsuranceNumber;

    public Employee(String name, double annualSalary, Date hireDate, String nationalInsuranceNumber) {
        super(name);
        this.annualSalary = annualSalary;
        this.hireDate = new Date(hireDate.getTime());
        this.nationalInsuranceNumber = nationalInsuranceNumber;
    }

    public double getAnnualSalary() { 
    	return annualSalary; 
    	}
    public Date getHireDate() { 
    	return new Date(hireDate.getTime()); 
    	}
    public String getNationalInsuranceNumber() { 
    	return nationalInsuranceNumber; 
    	}

    public void setAnnualSalary(double s) { 
    	annualSalary = s; 
    	}

    @Override
    public int compareTo(Employee other) {
        return Double.compare(this.annualSalary, other.annualSalary);
    }

    public static final Comparator<Employee> BY_NAME = Comparator.comparing(Person::getName);
    public static final Comparator<Employee> BY_HIRE_DATE = Comparator.comparing(Employee::getHireDate);

    @Override
    public String toString() {
        return "Employee, " + getName() + ", "+ annualSalary;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Employee e)) return false;
        return super.equals(o) && Double.compare(annualSalary, e.annualSalary) == 0
                && nationalInsuranceNumber.equals(e.nationalInsuranceNumber);
    }

    @Override 
    public int hashCode() { 
    	return Objects.hash(getName(), annualSalary); 
    	}

    @Override
    public Employee clone() {
        Employee copy = (Employee) super.clone();
        copy.hireDate = new Date(hireDate.getTime());
        return copy;
    }
}

package users;

import enums.Language;
import java.io.Serializable;

public class Employee extends User implements Serializable {

    private String employeeId;
    private double salary;
    private String department;
    private String hireDate;

    public Employee(String id, String firstName, String lastName, String email, 
                    String password, Language language) {
        super(id, firstName, lastName, email, password, language);
        this.employeeId = id;
    }

    public Employee(String id, String firstName, String lastName, String email, 
                    String password, Language language, double salary, String department) {
        this(id, firstName, lastName, email, password, language);
        this.salary = salary;
        this.department = department;
        this.hireDate = java.time.LocalDate.now().toString();
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public double getSalary() {
        return salary;
    }

    public String getDepartment() {
        return department;
    }

    public String getHireDate() {
        return hireDate;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    @Override
    public String toString() {
        return super.toString() +
                ", EmployeeID: " + employeeId +
                ", Department: " + (department != null ? department : "N/A") +
                ", Salary: " + salary;
    }
}
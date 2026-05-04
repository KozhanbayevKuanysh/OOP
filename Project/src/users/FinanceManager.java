package users;

import enums.Language;
import enums.TransactionType;
import models.FinancialTransaction;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class FinanceManager extends Employee implements Serializable {

    public FinanceManager(String id, String firstName, String lastName, String email, 
                         String password, Language language) {
        super(id, firstName, lastName, email, password, language);
    }

    public void processTuitionPayment(Student student, double amount) {
        System.out.println("Tuition payment processed for " + student.getFullName() + ": $" + amount);
    }

    public void awardScholarship(Student student, double amount) {
        System.out.println("Scholarship awarded to " + student.getFullName() + ": $" + amount);
    }

    public void issueRefund(Student student, double amount) {
        System.out.println("Refund issued to " + student.getFullName() + ": $" + amount);
    }

    public double getSalaryInfo(Employee employee) {
        return employee.getSalary();
    }

    public String viewFinanceReport() {
        return "Finance Report \nTotal transactions processed.";
    }

    public List<FinancialTransaction> viewAllTransactions() {
        System.out.println("Viewing all financial transactions.");
        return new ArrayList<>();
    }

    @Override
    public String toString() {
        return super.toString() + " (Finance Manager)";
    }
}
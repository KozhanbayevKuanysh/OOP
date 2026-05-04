package utils;

import models.FinancialTransaction;
import enums.TransactionType;
import users.Student;
import users.Employee;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class FinanceOffice implements Serializable {

    private static FinanceOffice instance;
    private List<FinancialTransaction> transactions = new ArrayList<>();

    private FinanceOffice() {}

    public static synchronized FinanceOffice getInstance() {
        if (instance == null) {
            instance = new FinanceOffice();
        }
        return instance;
    }

    public void processTuitionPayment(Student student, double amount) {
        FinancialTransaction tx = new FinancialTransaction(
            "TX" + System.currentTimeMillis(), 
            student.getId(), 
            TransactionType.TUITION_FEE, 
            amount, 
            "Tuition payment for " + student.getFullName()
        );
        transactions.add(tx);
        Logger.getInstance().log("Tuition payment processed: $" + amount + " for " + student.getFullName());
    }

    public void awardScholarship(Student student, double amount) {
        FinancialTransaction tx = new FinancialTransaction(
            "TX" + System.currentTimeMillis(), 
            student.getId(), 
            TransactionType.SCHOLARSHIP, 
            amount, 
            "Scholarship awarded to " + student.getFullName()
        );
        transactions.add(tx);
        Logger.getInstance().log("Scholarship awarded: $" + amount + " to " + student.getFullName());
    }

    public void issueRefund(Student student, double amount) {
        FinancialTransaction tx = new FinancialTransaction(
            "TX" + System.currentTimeMillis(), 
            student.getId(), 
            TransactionType.REFUND, 
            amount, 
            "Refund issued to " + student.getFullName()
        );
        transactions.add(tx);
        Logger.getInstance().log("Refund issued: $" + amount + " to " + student.getFullName());
    }

    public double getSalary(Employee employee) {
        return employee.getSalary();
    }

    public List<FinancialTransaction> getAllTransactions() {
        return new ArrayList<>(transactions);
    }

    public String generateFinancialReport() {
        return "Finance Report \nTotal transactions: " + transactions.size();
    }

    public void generateTotalReport(List<FinancialTransaction> transactions) {
        System.out.println("Generating total financial report with " + transactions.size() + " transactions.");
    }

    @Override
    public String toString() {
        return "FinanceOffice [transactions: " + transactions.size() + "]";
    }
}
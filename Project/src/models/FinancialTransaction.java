package models;

import enums.TransactionType;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Objects;

public class FinancialTransaction implements Serializable {

    private String transactionId;
    private String studentUsername;
    private TransactionType type;
    private double amount;
    private String date;
    private String description;

    public FinancialTransaction(String transactionId, String studentUsername, 
                                TransactionType type, double amount, String description) {
        this.transactionId = transactionId;
        this.studentUsername = studentUsername;
        this.type = type;
        this.amount = amount;
        this.date = LocalDateTime.now().toString();
        this.description = description;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public String getStudentUsername() {
        return studentUsername;
    }

    public TransactionType getType() {
        return type;
    }

    public double getAmount() {
        return amount;
    }

    public String getDate() {
        return date;
    }

    public String getDescription() {
        return description;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof FinancialTransaction)) return false;
        FinancialTransaction that = (FinancialTransaction) o;
        return Objects.equals(transactionId, that.transactionId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(transactionId);
    }

    @Override
    public String toString() {
        return transactionId + " | " + type + " | " + amount + " | " + description;
    }
}
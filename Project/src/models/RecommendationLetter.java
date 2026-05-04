package models;

import users.Student;
import users.Teacher;
import java.io.Serializable;
import java.time.LocalDate;

public class RecommendationLetter implements Serializable, Printable {

    private String letterId;
    private Teacher author;
    private Student student;
    private String content;
    private String date;
    private boolean isApproved = false;

    public RecommendationLetter(String letterId, Teacher author, Student student, String content) {
        this.letterId = letterId;
        this.author = author;
        this.student = student;
        this.content = content;
        this.date = LocalDate.now().toString();
    }

    public void approve() {
        this.isApproved = true;
    }

    public boolean isApproved() {
        return isApproved;
    }

    public Teacher getAuthor() {
        return author;
    }

    public Student getStudent() {
        return student;
    }

    public String getContent() {
        return content;
    }

    public String getDate() {
        return date;
    }

    @Override
    public void print() {
        System.out.println("Recommendation Letter");
        System.out.println("For: " + student.getFullName());
        System.out.println("From: " + author.getFullName());
        System.out.println("Date: " + date);
        System.out.println("Approved: " + isApproved);
        System.out.println("Content: " + content);
    }

    @Override
    public String generatePDF() {
        return "PDF generated for Recommendation Letter " + letterId;
    }

    @Override
    public String toString() {
        return "RecommendationLetter for " + student.getFullName() + " by " + author.getFullName();
    }
}
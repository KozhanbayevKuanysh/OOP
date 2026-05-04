package models;

import users.Student;
import java.io.Serializable;
import java.util.Objects;

public class Mark implements Serializable, Comparable<Mark> {

    private double firstAttestation;
    private double secondAttestation;
    private double finalExam;
    private Student student;
    private Course course;

    public Mark(Student student, Course course, double first, double second, double finalExam) {
        this.student = student;
        this.course = course;
        this.firstAttestation = Math.max(0, Math.min(100, first));
        this.secondAttestation = Math.max(0, Math.min(100, second));
        this.finalExam = Math.max(0, Math.min(100, finalExam));
    }

    public double getTotal() {
        return 0.3 * firstAttestation + 0.3 * secondAttestation + 0.4 * finalExam;
    }

    public String getLetterGrade() {
        double score = getTotal();
        if (score >= 90) return "A";
        if (score >= 80) return "B";
        if (score >= 70) return "C";
        if (score >= 60) return "D";
        return "F";
    }

    public double getGpa() {
        return switch (getLetterGrade()) {
            case "A" -> 4.0;
            case "B" -> 3.0;
            case "C" -> 2.0;
            case "D" -> 1.0;
            default -> 0.0;
        };
    }

    public boolean isPassed() {
        return getTotal() >= 60;
    }

    public double getFirstAttestation() { return firstAttestation; }
    public double getSecondAttestation() { return secondAttestation; }
    public double getFinalExam() { return finalExam; }
    public Student getStudent() { return student; }
    public Course getCourse() { return course; }

    @Override
    public int compareTo(Mark o) {
        return Double.compare(this.getTotal(), o.getTotal());
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Mark)) return false;
        Mark mark = (Mark) o;
        return Objects.equals(student, mark.student) && Objects.equals(course, mark.course);
    }

    @Override
    public int hashCode() {
        return Objects.hash(student, course);
    }

    @Override
    public String toString() {
        return student.getFullName() + " - " + course.getName() + ": " + 
               String.format("%.1f", getTotal()) + " (" + getLetterGrade() + ")";
    }
}
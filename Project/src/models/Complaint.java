package models;

import enums.UrgencyLevel;
import users.Student;
import users.Teacher;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Objects;

public class Complaint implements Serializable, Comparable<Complaint> {

    private String complaintId;
    private Teacher teacher;
    private Student student;
    private UrgencyLevel urgency;
    private String description;
    private String timestamp;
    private boolean isResolved = false;

    public Complaint(Teacher teacher, Student student, UrgencyLevel urgency, String description) {
        this.complaintId = "C" + System.currentTimeMillis();
        this.teacher = teacher;
        this.student = student;
        this.urgency = urgency;
        this.description = description;
        this.timestamp = LocalDateTime.now().toString();
    }

    public UrgencyLevel getUrgency() {
        return urgency;
    }

    public Teacher getTeacher() {
        return teacher;
    }

    public Student getStudent() {
        return student;
    }

    public boolean isResolved() {
        return isResolved;
    }

    public void setResolved(boolean resolved) {
        this.isResolved = resolved;
    }

    @Override
    public int compareTo(Complaint o) {
        return this.urgency.compareTo(o.urgency); // higher urgency first
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Complaint)) return false;
        Complaint that = (Complaint) o;
        return Objects.equals(complaintId, that.complaintId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(complaintId);
    }

    @Override
    public String toString() {
        return "Complaint[" + urgency + "] from " + teacher.getFullName() + 
               " about " + student.getFullName() + " - " + description;
    }
}
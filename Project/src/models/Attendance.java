package models;

import users.Student;
import java.io.Serializable;
import java.util.Objects;

public class Attendance implements Serializable {

    private String attendanceId;
    private Student student;
    private Lesson lesson;
    private String date;
    private boolean isPresent;

    public Attendance(String attendanceId, Student student, Lesson lesson, String date, boolean isPresent) {
        this.attendanceId = attendanceId;
        this.student = student;
        this.lesson = lesson;
        this.date = date;
        this.isPresent = isPresent;
    }

    public boolean isPresent() {
        return isPresent;
    }

    public Student getStudent() {
        return student;
    }

    public Lesson getLesson() {
        return lesson;
    }

    public String getDate() {
        return date;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Attendance)) return false;
        Attendance that = (Attendance) o;
        return Objects.equals(attendanceId, that.attendanceId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(attendanceId);
    }

    @Override
    public String toString() {
        return student.getFullName() + " - " + lesson.getLessonType() + " on " + date + 
               ": " + (isPresent ? "Present" : "Absent");
    }
}
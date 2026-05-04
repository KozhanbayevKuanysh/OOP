package users;

import enums.Language;
import exceptions.MaxCreditsExceededException;
import exceptions.MaxFailsExceededException;
import models.Course;
import models.Mark;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Student extends User implements Serializable {

    private String studentId;
    private double gpa;
    private int credits = 0;
    private int failCount = 0;
    private int year;
    private String major;

    private List<Course> courses = new ArrayList<>();
    private List<Mark> marks = new ArrayList<>();

    public Student(String id, String firstName, String lastName, String email, 
                   String password, Language language, int year, String major) {
        super(id, firstName, lastName, email, password, language);
        this.studentId = id;
        this.year = year;
        this.major = major;
        this.gpa = 0.0;
    }

    public void registerForCourse(Course course) throws MaxCreditsExceededException {
        if (course == null || !course.isOpenForRegistration()) {
            System.out.println("Course is not open for registration.");
            return;
        }

        if (credits + course.getCredits() > 21) {
            throw new MaxCreditsExceededException("Maximum credits exceeded", credits);
        }

        course.addStudent(this);
    }

    public void addMark(Mark mark) {
        if (mark != null && !marks.contains(mark)) {
            marks.add(mark);
            credits += mark.getCourse().getCredits();

            if (!mark.isPassed()) {
                failCount++;
                if (failCount > 3) {
                    try {
                        throw new MaxFailsExceededException(failCount);
                    } catch (MaxFailsExceededException e) {
                        System.err.println("WARNING: " + e.getMessage());
                    }
                }
            }
            recalculateGPA();
        }
    }

    private void recalculateGPA() {
        if (marks.isEmpty()) {
            this.gpa = 0.0;
            return;
        }
        double total = marks.stream()
                .mapToDouble(Mark::getGpa)
                .sum();
        this.gpa = total / marks.size();
    }

    public void viewTranscript() {
        System.out.println("TRANSCRIPT");
        System.out.println("Student: " + getFullName() + " (" + studentId + ")");
        System.out.println("Year: " + year + " | Major: " + major);
        System.out.println("GPA: " + String.format("%.2f", gpa));
        System.out.println("Credits: " + credits + "/21 | Fails: " + failCount + "/3");
        System.out.println("---");

        for (Mark mark : marks) {
            System.out.println(mark);
        }
        System.out.println("---");
    }

    public String getTranscript() {
        StringBuilder sb = new StringBuilder();
        sb.append("Transcript for ").append(getFullName()).append("\n");
        sb.append("ID: ").append(studentId).append("\n");
        sb.append("GPA: ").append(String.format("%.2f", gpa)).append("\n");
        sb.append("Credits: ").append(credits).append("\n\n");

        for (Mark m : marks) {
            sb.append(m).append("\n");
        }
        return sb.toString();
    }

    public String getStudentId() { return studentId; }
    public double getGpa() { return gpa; }
    public int getCredits() { return credits; }
    public int getFailCount() { return failCount; }
    public int getYear() { return year; }
    public String getMajor() { return major; }

    public List<Course> getCourses() { return new ArrayList<>(courses); }
    public List<Mark> getMarks() { return new ArrayList<>(marks); }

    public void addCourse(Course course) {
        if (!courses.contains(course)) {
            courses.add(course);
        }
    }

    @Override
    public String toString() {
        return super.toString() +
                ", StudentID: " + studentId +
                ", Year: " + year +
                ", Major: " + major +
                ", GPA: " + String.format("%.2f", gpa) +
                ", Credits: " + credits;
    }
}
package models;

import enums.CourseType;
import users.Student;
import users.Teacher;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Course implements Serializable {

    private String courseId;
    private String name;
    private int credits;
    private CourseType courseType;
    private String targetMajor;
    private int targetYear;
    private boolean isOpenForRegistration = true;

    private List<Teacher> teachers = new ArrayList<>();
    private List<Student> students = new ArrayList<>();
    private List<Lesson> lessons = new ArrayList<>();
    private List<Mark> marks = new ArrayList<>();

    public Course(String courseId, String name, int credits, CourseType courseType) {
        this.courseId = courseId;
        this.name = name;
        this.credits = credits;
        this.courseType = courseType;
    }

    public void addTeacher(Teacher teacher) {
        if (teacher != null && !teachers.contains(teacher)) {
            teachers.add(teacher);
        }
    }

    public void addStudent(Student student) {
        if (student != null && !students.contains(student)) {
            students.add(student);
            student.addCourse(this);   // bidirectional
        }
    }

    public void addLesson(Lesson lesson) {
        if (lesson != null) {
            lessons.add(lesson);
        }
    }

    public void removeStudent(Student student) {
        students.remove(student);
    }

    // Getters
    public String getCourseId() { return courseId; }
    public String getName() { return name; }
    public int getCredits() { return credits; }
    public CourseType getCourseType() { return courseType; }
    public String getTargetMajor() { return targetMajor; }
    public int getTargetYear() { return targetYear; }
    public boolean isOpenForRegistration() { return isOpenForRegistration; }

    public List<Teacher> getTeachers() { return new ArrayList<>(teachers); }
    public List<Student> getStudents() { return new ArrayList<>(students); }
    public List<Lesson> getLessons() { return new ArrayList<>(lessons); }
    public List<Mark> getMarks() { return new ArrayList<>(marks); }

    public void setOpenForRegistration(boolean open) {
        this.isOpenForRegistration = open;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Course)) return false;
        Course course = (Course) o;
        return Objects.equals(courseId, course.courseId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(courseId);
    }

    @Override
    public String toString() {
        return name + " (" + courseId + ") - " + credits + " credits";
    }
}
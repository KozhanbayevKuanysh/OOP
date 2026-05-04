package users;

import enums.Language;
import enums.TeacherPosition;
import enums.UrgencyLevel;
import models.Course;
import models.Lesson;
import models.Mark;
import research.ResearchPaper;
import research.ResearchProject;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

public class Teacher extends Employee implements Serializable {

    private TeacherPosition position;
    private List<Course> courses = new ArrayList<>();
    private double rating = 0.0;
    private int ratingCount = 0;
    private List<ResearchPaper> papers = new ArrayList<>();
    private List<ResearchProject> projects = new ArrayList<>();

    public Teacher(String id, String firstName, String lastName, String email, 
                   String password, Language language, TeacherPosition position) {
        super(id, firstName, lastName, email, password, language);
        this.position = position;
    }

    public List<Course> viewCourses() {
        return new ArrayList<>(courses);
    }

    public void manageCourse(Course course) {
        if (course != null && !courses.contains(course)) {
            courses.add(course);
            course.addTeacher(this);
        }
    }

    public void putMark(Student student, Course course, Mark mark) {
        if (student != null && course != null && mark != null) {
            student.addMark(mark);
            System.out.println("Mark for " + student.getFullName() + " in " + course.getName() + " added.");
        }
    }

    public List<Student> viewStudents() {
        List<Student> allStudents = new ArrayList<>();
        for (Course c : courses) {
            allStudents.addAll(c.getStudents());
        }
        return allStudents;
    }

    public double getRating() {
        return ratingCount == 0 ? 0.0 : rating / ratingCount;
    }

    public void addRating(double newRating) {
        if (newRating >= 1 && newRating <= 5) {
            rating += newRating;
            ratingCount++;
        }
    }

    public boolean isProfessor() {
        return position == TeacherPosition.PROFESSOR;
    }

    public TeacherPosition getPosition() {
        return position;
    }

    public void addPaper(ResearchPaper paper) {
        if (paper != null) papers.add(paper);
    }

    public List<ResearchPaper> getPapers() {
        return new ArrayList<>(papers);
    }

    public List<ResearchProject> getProjects() {
        return new ArrayList<>(projects);
    }

    public void printPapers(Comparator<ResearchPaper> c) {
        List<ResearchPaper> sorted = new ArrayList<>(papers);
        sorted.sort(c);
        System.out.println("Papers of " + getFullName() + ":");
        sorted.forEach(System.out::println);
    }

    public ResearchPaper getTopCitedPaper() {
        return papers.stream()
                .max(Comparator.comparingInt(ResearchPaper::getCitations))
                .orElse(null);
    }

    public int calculateHIndex() {
        List<ResearchPaper> sorted = new ArrayList<>(papers);
        sorted.sort((a, b) -> Integer.compare(b.getCitations(), a.getCitations()));
        int h = 0;
        for (int i = 0; i < sorted.size(); i++) {
            if (sorted.get(i).getCitations() >= i + 1) {
                h = i + 1;
            } else break;
        }
        return h;
    }

    public void sendComplaint(Student student, UrgencyLevel urgency, String description) {
        System.out.println("Complaint sent about " + student.getFullName() + " (Urgency: " + urgency + ")");
    }

    public String generateMarksReport(Course course) {
        StringBuilder sb = new StringBuilder("Marks Report for " + course.getName() + "\n");
        course.getMarks().forEach(m -> sb.append(m).append("\n"));
        return sb.toString();
    }

    @Override
    public String toString() {
        return super.toString() + 
               ", Position: " + position + 
               ", Rating: " + String.format("%.2f", getRating());
    }
}
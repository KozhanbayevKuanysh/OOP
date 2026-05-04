package lab1;

import java.util.ArrayList;
import Prac2.Student;

public class GradeBook {

    private Course4 course;
    private ArrayList<Student> students = new ArrayList<>();
    private ArrayList<Integer> grades = new ArrayList<>();

    public GradeBook(Course4 course) {
        this.course = course;
    }

    public void addStudent(Student s, int grade) {
        students.add(s);
        grades.add(grade);
    }

    public void displayMessage() {
        System.out.println("Welcome to the grade book for " + course.getName());
    }

    public double determineClassAverage() {
        int sum = 0;
        for (int g : grades) sum += g;
        return (double) sum / grades.size();
    }

    public void displayGradeReport() {
        int max = grades.get(0);
        int min = grades.get(0);
        int maxIndex = 0;
        int minIndex = 0;

        for (int i = 0; i < grades.size(); i++) {
            if (grades.get(i) > max) {
                max = grades.get(i);
                maxIndex = i;
            }
            if (grades.get(i) < min) {
                min = grades.get(i);
                minIndex = i;
            }
        }

        System.out.println("Class average is " + determineClassAverage());
        System.out.println("Lowest grade is " + min + " (" + students.get(minIndex) + ")");
        System.out.println("Highest grade is " + max + " (" + students.get(maxIndex) + ")");
    }

    @Override
    public String toString() {
        return "GradeBook for: " + course;
    }
    public static void main(String[] args) {}
}

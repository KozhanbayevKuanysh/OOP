package Test;

import users.*;
import enums.*;
import models.Course;
import system.UniversitySystem;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        UniversitySystem system = UniversitySystem.getInstance();

        Admin admin = new Admin("A001", "Assylzhan", "Izbassar", "admin@kbtu.kz", 
                               "admin123", Language.EN);

        Student student = new Student("S001", "Akerke", "Student", "akerke@kbtu.kz", 
                                     "student123", Language.RU, 2, "Computer Science");

        Teacher teacher = new Teacher("T001", "Dariya", "Teacher", "dariya@kbtu.kz", 
                                     "teacher123", Language.EN, TeacherPosition.PROFESSOR);

        Manager manager = new Manager("M001", "Aman", "Manager", "aman@kbtu.kz", 
                                     "manager123", Language.KZ, 700000, ManagerType.DEPARTMENT);

        system.addUser(admin);
        system.addUser(student);
        system.addUser(teacher);
        system.addUser(manager);

        System.out.println("---");
        System.out.println("Total users: " + system.getUsers().size());

        // Test login
        User loggedIn = system.login("admin@kbtu.kz", "admin123");
        if (loggedIn != null) {
            System.out.println("Login successful: " + loggedIn.getFullName());
        }

        // Example: Manager assigns course
        Course oopCourse = new Course("CS101", "Object Oriented Programming", 
                                     6, CourseType.MAJOR);
        
        manager.assignCourseToTeacher(oopCourse, teacher);

        System.out.println("\nSystem initialization completed.");
    }
}
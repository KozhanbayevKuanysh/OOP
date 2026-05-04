package system;

import users.User;
import models.Course;
import system.News;
import system.ResearchJournal;
import models.Room;
import models.Startup;
import utils.Database;
import utils.Logger;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class UniversitySystem implements Serializable {

    private static UniversitySystem instance;

    private List<User> users = new ArrayList<>();
    private List<Course> courses = new ArrayList<>();
    private List<News> newsList = new ArrayList<>();
    private List<ResearchJournal> journals = new ArrayList<>();
    private List<Room> rooms = new ArrayList<>();
    private List<Startup> startups = new ArrayList<>();

    private UniversitySystem() {
        Logger.getInstance().log("UniversitySystem initialized");
    }

    public static synchronized UniversitySystem getInstance() {
        if (instance == null) {
            instance = new UniversitySystem();
        }
        return instance;
    }

    // Users
    public void addUser(User user) {
        if (user != null && !users.contains(user)) {
            users.add(user);
            Database.getInstance().save(user);
            Logger.getInstance().log("User added: " + user.getFullName());
        }
    }

    public void removeUser(String userId) {
        boolean removed = users.removeIf(u -> u.getId().equals(userId));
        if (removed) {
            Logger.getInstance().log("User removed: ID " + userId);
        }
    }

    public User login(String email, String password) {
        for (User user : users) {
            if (user.login(email, password)) {
                Logger.getInstance().log("Successful login: " + user.getFullName());
                return user;
            }
        }
        Logger.getInstance().log("Failed login attempt for email: " + email);
        return null;
    }

    public User findUserById(String id) {
        return users.stream()
                .filter(u -> u.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public List<User> getUsers() {
        return new ArrayList<>(users);
    }

    // Other entities
    public void addCourse(Course course) {
        if (course != null && !courses.contains(course)) {
            courses.add(course);
        }
    }

    public List<Course> getCourses() {
        return new ArrayList<>(courses);
    }

    public void addNews(News news) {
        if (news != null) {
            newsList.add(news);
        }
    }

    public List<News> getNews() {
        return new ArrayList<>(newsList);
    }

    public void addJournal(ResearchJournal journal) {
        if (journal != null && !journals.contains(journal)) {
            journals.add(journal);
        }
    }

    public List<ResearchJournal> getJournals() {
        return new ArrayList<>(journals);
    }

    public void addRoom(Room room) {
        if (room != null && !rooms.contains(room)) {
            rooms.add(room);
        }
    }

    public List<Room> getRooms() {
        return new ArrayList<>(rooms);
    }

    public List<User> searchUsersByRegex(String regex) {
        return users.stream()
                .filter(u -> u.getFullName().matches(".*" + regex + ".*")).toList();
    }

    @Override
    public String toString() {
        return "UniversitySystem [users: " + users.size() +
                ", courses: " + courses.size() +
                ", journals: " + journals.size() + "]";
    }
}
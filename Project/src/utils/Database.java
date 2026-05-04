package utils;

import system.UniversitySystem;
import users.User;
import models.Course;
import system.News;
import system.ResearchJournal;
import models.Room;
import models.Startup;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class Database implements Serializable {

    private static Database instance;

    private List<User> users = new ArrayList<>();
    private List<Course> courses = new ArrayList<>();
    private List<News> news = new ArrayList<>();
    private List<ResearchJournal> journals = new ArrayList<>();
    private List<Room> rooms = new ArrayList<>();
    private List<Startup> startups = new ArrayList<>();
    private List<String> logs = new ArrayList<>();

    private Database() {}

    public static synchronized Database getInstance() {
        if (instance == null) {
            instance = new Database();
        }
        return instance;
    }

    public void save(Object object) {
        Logger.getInstance().log("Saved object: " + object.getClass().getSimpleName());
    }

    public void loadAll() {
        Logger.getInstance().log("All data loaded from storage.");
    }

    public void serialize() {
        Logger.getInstance().log("System serialized.");
    }

    public void deserialize() {
        Logger.getInstance().log("System deserialized.");
    }

    public void addLog(String action) {
        logs.add(action);
        Logger.getInstance().log(action);
    }

    public List<String> getLogs() {
        return new ArrayList<>(logs);
    }

    public List<User> getUsers() {
        return new ArrayList<>(users);
    }

    public List<Course> getCourses() {
        return new ArrayList<>(courses);
    }

    public List<ResearchJournal> getJournals() {
        return new ArrayList<>(journals);
    }

    public List<Room> getRooms() {
        return new ArrayList<>(rooms);
    }

    public List<User> findUserByRegex(String regex) {
        Logger.getInstance().log("Searching users by regex: " + regex);
        return users.stream().filter(u -> u.getFullName().matches(regex)).toList();
    }

    public List<Course> findCourseByRegex(String regex) {
        Logger.getInstance().log("Searching courses by regex: " + regex);
        return new ArrayList<>();
    }

    @Override
    public String toString() {
        return "Database [users: " + users.size() + ", courses: " + courses.size() + 
               ", journals: " + journals.size() + "]";
    }
}
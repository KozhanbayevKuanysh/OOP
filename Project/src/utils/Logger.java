package utils;

import enums.Language;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class Logger implements Serializable {

    private static Logger instance;
    private List<String> logs = new ArrayList<>();
    private Language language = Language.EN;

    private Logger() {}

    public static synchronized Logger getInstance() {
        if (instance == null) {
            instance = new Logger();
        }
        return instance;
    }

    public void log(String message) {
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        String logEntry = "[" + timestamp + "] " + message;
        logs.add(logEntry);
        System.out.println(logEntry);
    }

    public List<String> getLogs() {
        return new ArrayList<>(logs); // defensive copy
    }

    public void clearLogs() {
        logs.clear();
        log("Logs have been cleared.");
    }

    public void setLanguage(Language language) {
        this.language = language;
    }

    public Language getLanguage() {
        return language;
    }

    @Override
    public String toString() {
        return "Logger [total logs: " + logs.size() + ", language: " + language + "]";
    }
}
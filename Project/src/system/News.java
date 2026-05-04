package system;

import users.User;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class News implements Serializable {

    private String newsId;
    private String title;
    private String content;
    private String topic;
    private List<String> comments = new ArrayList<>();
    private boolean isPinned = false;
    private User author;
    private String publishDate;

    public News(String newsId, String title, String content, String topic, User author) {
        this.newsId = newsId;
        this.title = title;
        this.content = content;
        this.topic = topic;
        this.author = author;
        this.publishDate = java.time.LocalDate.now().toString();
    }

    public void addComment(String comment) {
        if (comment != null) {
            comments.add(comment);
        }
    }

    public void pin() {
        this.isPinned = true;
    }

    public void unpin() {
        this.isPinned = false;
    }

    public boolean isPinned() {
        return isPinned;
    }

    public boolean isResearchTopic() {
        return "Research".equalsIgnoreCase(topic);
    }

    public List<String> getComments() {
        return new ArrayList<>(comments);
    }

    public User getAuthor() {
        return author;
    }

    public String getTitle() {
        return title;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof News)) return false;
        News news = (News) o;
        return Objects.equals(newsId, news.newsId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(newsId);
    }

    @Override
    public String toString() {
        return (isPinned ? "[PINNED] " : "") + 
               "News: " + title + " (" + topic + ")";
    }
}
package pr5.io.model;

import java.io.Serializable;

public class Book implements Serializable {
    private String title;
    private String author;
    private transient int visitCount;

    public Book(String title, String author) {
        this.title = title;
        this.author = author;
        this.visitCount = 0;
    }

    public void visit() {
        visitCount++;
    }

    @Override
    public String toString() {
        return title + " by " + author + " ,visits: " + visitCount + ".";
    }
}
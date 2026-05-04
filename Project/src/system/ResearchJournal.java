package system;

import enums.JournalCategory;
import research.ResearchPaper;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

public class ResearchJournal implements Observable, Serializable {

    private String journalId;
    private String name;
    private JournalCategory category;
    private List<ResearchPaper> papers = new ArrayList<>();
    private List<Observer> subscribers = new ArrayList<>();
    private String issn;
    private int foundedYear;

    public ResearchJournal(String journalId, String name, JournalCategory category, String issn) {
        this.journalId = journalId;
        this.name = name;
        this.category = category;
        this.issn = issn;
    }

    @Override
    public void subscribe(Observer observer) {
        if (observer != null && !subscribers.contains(observer)) {
            subscribers.add(observer);
        }
    }

    @Override
    public void unsubscribe(Observer observer) {
        subscribers.remove(observer);
    }

    @Override
    public void notifyObservers(ResearchPaper paper) {
        for (Observer observer : subscribers) {
            observer.update(paper, this.name);
        }
    }

    public void publishPaper(ResearchPaper paper) {
        if (paper != null) {
            papers.add(paper);
            notifyObservers(paper);
            System.out.println("Paper '" + paper.getTitle() + "' published in " + name);
        }
    }

    public List<ResearchPaper> getPapers() {
        return new ArrayList<>(papers);
    }

    public List<Observer> getSubscribers() {
        return new ArrayList<>(subscribers);
    }

    public ResearchPaper getTopCitedPaper() {
        return papers.stream()
                .max(Comparator.comparingInt(ResearchPaper::getCitations))
                .orElse(null);
    }

    public String getName() {
        return name;
    }

    public JournalCategory getCategory() {
        return category;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ResearchJournal)) return false;
        ResearchJournal that = (ResearchJournal) o;
        return Objects.equals(journalId, that.journalId) || Objects.equals(issn, that.issn);
    }

    @Override
    public int hashCode() {
        return Objects.hash(journalId, issn);
    }

    @Override
    public String toString() {
        return "ResearchJournal{" +
                "name='" + name + '\'' +
                ", category=" + category +
                ", papers=" + papers.size() +
                '}';
    }
}
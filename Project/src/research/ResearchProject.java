package research;

import exceptions.NonResearcherJoinException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class ResearchProject implements Serializable {

    private String projectId;
    private String topic;
    private String startDate;
    private String endDate;
    private List<ResearchPaper> publishedPapers = new ArrayList<>();
    private List<Researcher> participants = new ArrayList<>();
    private double budget;

    public ResearchProject(String projectId, String topic) {
        this.projectId = projectId;
        this.topic = topic;
    }

    public void addParticipant(Researcher researcher) throws NonResearcherJoinException {
        if (researcher == null) {
            throw new NonResearcherJoinException("Researcher cannot be null");
        }
        if (!participants.contains(researcher)) {
            participants.add(researcher);
        }
    }

    public void removeParticipant(Researcher researcher) {
        participants.remove(researcher);
    }

    public void addPaper(ResearchPaper paper) {
        if (paper != null && !publishedPapers.contains(paper)) {
            publishedPapers.add(paper);
        }
    }

    public List<Researcher> getParticipants() {
        return new ArrayList<>(participants);
    }

    public List<ResearchPaper> getPublishedPapers() {
        return new ArrayList<>(publishedPapers);
    }

    public String getTopic() {
        return topic;
    }

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ResearchProject)) return false;
        ResearchProject that = (ResearchProject) o;
        return Objects.equals(projectId, that.projectId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(projectId);
    }

    @Override
    public String toString() {
        return "ResearchProject{" +
                "projectId='" + projectId + '\'' +
                ", topic='" + topic + '\'' +
                ", participants=" + participants.size() +
                ", papers=" + publishedPapers.size() +
                '}';
    }
}
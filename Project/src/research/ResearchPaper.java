package research;

import enums.CitationFormat;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;

public class ResearchPaper implements Serializable, Comparable<ResearchPaper> {

    private String paperId;
    private String title;
    private List<String> authors;
    private String journal;
    private int pages;
    private String date;
    private String doi;
    private int citations;
    private String paperAbstract;

    public ResearchPaper(String paperId, String title, List<String> authors, 
                         String journal, int pages, String date, String doi) {
        this.paperId = paperId;
        this.title = title;
        this.authors = authors;
        this.journal = journal;
        this.pages = pages;
        this.date = date;
        this.doi = doi;
        this.citations = 0;
        this.paperAbstract = "";
    }

    public String getCitation(CitationFormat format) {
        if (format == CitationFormat.BIBTEX) {
            return String.format("@article{%s,\n  title={%s},\n  author={%s},\n  journal={%s},\n  year={%s},\n  pages={%d},\n  doi={%s}\n}",
                    paperId, title, String.join(" and ", authors), journal, date.substring(0,4), pages, doi);
        } else {
            return String.format("%s. \"%s\". %s, %s, pp. %d. DOI: %s",
                    String.join(", ", authors), title, journal, date, pages, doi);
        }
    }

    public void addCitation() {
        this.citations++;
    }

    public int getCitations() {
        return citations;
    }

    public String getTitle() {
        return title;
    }

    public String getDate() {
        return date;
    }

    public int getPages() {
        return pages;
    }

    public String getDoi() {
        return doi;
    }

    public String getJournal() {
        return journal;
    }

    public List<String> getAuthors() {
        return authors;
    }

    public String getPaperAbstract() {
        return paperAbstract;
    }

    public void setPaperAbstract(String paperAbstract) {
        this.paperAbstract = paperAbstract;
    }

    @Override
    public int compareTo(ResearchPaper other) {
        return Integer.compare(other.citations, this.citations);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ResearchPaper)) return false;
        ResearchPaper that = (ResearchPaper) o;
        return Objects.equals(paperId, that.paperId) || 
               Objects.equals(doi, that.doi);
    }

    @Override
    public int hashCode() {
        return Objects.hash(paperId, doi);
    }

    @Override
    public String toString() {
        return String.format("\"%s\" (%s) - Citations: %d", 
                title, date, citations);
    }
}
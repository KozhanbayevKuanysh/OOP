package users;

import enums.DegreeType;
import enums.Language;
import models.Course;
import research.ResearchPaper;
import research.ResearchProject;
import research.Researcher;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class GraduateStudent extends Student implements Researcher, Serializable {

    private DegreeType degreeType;
    private Researcher supervisor;
    private List<ResearchPaper> diplomaProjects = new ArrayList<>();
    private List<ResearchPaper> papers = new ArrayList<>();
    private List<ResearchProject> projects = new ArrayList<>();

    public GraduateStudent(String id, String firstName, String lastName, String email, 
                           String password, Language language, int year, String major, 
                           DegreeType degreeType) {
        super(id, firstName, lastName, email, password, language, year, major);
        this.degreeType = degreeType;
    }

    public void setSupervisor(Researcher supervisor) {
        this.supervisor = supervisor;
    }

    public Researcher getSupervisor() {
        return supervisor;
    }

    public void addDiplomaProject(ResearchPaper paper) {
        if (paper != null) {
            diplomaProjects.add(paper);
            addPaper(paper);
        }
    }

    public List<ResearchPaper> getDiplomaProjects() {
        return new ArrayList<>(diplomaProjects);
    }

    public DegreeType getDegreeType() {
        return degreeType;
    }

    // Researcher Interface 
    @Override
    public int calculateHIndex() {
        List<ResearchPaper> allPapers = new ArrayList<>(papers);
        allPapers.sort((a, b) -> Integer.compare(b.getCitations(), a.getCitations()));
        
        int h = 0;
        for (int i = 0; i < allPapers.size(); i++) {
            if (allPapers.get(i).getCitations() >= i + 1) {
                h = i + 1;
            } else {
                break;
            }
        }
        return h;
    }

    @Override
    public void printPapers(Comparator<ResearchPaper> c) {
        List<ResearchPaper> sorted = new ArrayList<>(papers);
        sorted.sort(c);
        System.out.println("Graduate Student " + getFullName() + " papers:");
        sorted.forEach(System.out::println);
    }

    @Override
    public void addPaper(ResearchPaper paper) {
        if (paper != null && !papers.contains(paper)) {
            papers.add(paper);
        }
    }

    @Override
    public List<ResearchPaper> getPapers() {
        return new ArrayList<>(papers);
    }

    @Override
    public List<ResearchProject> getProjects() {
        return new ArrayList<>(projects);
    }

    @Override
    public ResearchPaper getTopCitedPaper() {
        return papers.stream()
                .max(Comparator.comparingInt(ResearchPaper::getCitations))
                .orElse(null);
    }
}
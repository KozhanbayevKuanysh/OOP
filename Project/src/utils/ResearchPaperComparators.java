package utils;

import research.ResearchPaper;
import java.util.Comparator;

public class ResearchPaperComparators {
    
    public static Comparator<ResearchPaper> byDate = (p1, p2) -> p2.getDate().compareTo(p1.getDate());
    
    public static Comparator<ResearchPaper> byPages = Comparator.comparingInt(ResearchPaper::getPages);
}
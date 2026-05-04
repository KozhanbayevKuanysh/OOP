package system;

import research.ResearchPaper;

public interface Observer {
    void update(ResearchPaper paper, String journalName);
}
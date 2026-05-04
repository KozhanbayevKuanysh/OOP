package system;

import research.ResearchPaper;

public interface Observable {
    void subscribe(Observer observer);
    void unsubscribe(Observer observer);
    void notifyObservers(ResearchPaper paper);
}
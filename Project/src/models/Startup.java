package models;

import users.Student;
import utils.Logger;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Startup implements Serializable {

    private String startupId;
    private String name;
    private String description;
    private double funding;
    private List<Student> participants = new ArrayList<>();
    private String foundedDate;

    public Startup(String startupId, String name, String description, double funding) {
        this.startupId = startupId;
        this.name = name;
        this.description = description;
        this.funding = funding;
        this.foundedDate = LocalDateTime.now().toString();
    }

    public void addParticipant(Student student) {
        if (!participants.contains(student)) {
            participants.add(student);
            Logger.getInstance().log(student.getFullName() + " joined startup " + name);
        }
    }

    public void removeParticipant(Student student) {
        participants.remove(student);
    }

    public void addFunding(double amount) {
        this.funding += amount;
        Logger.getInstance().log("Added $" + amount + " funding to startup " + name);
    }

    public List<Student> getParticipants() {
        return new ArrayList<>(participants);
    }

    public double getFunding() {
        return funding;
    }

    public String getName() {
        return name;
    }

    public String getFoundedDate() {
        return foundedDate;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Startup)) return false;
        Startup startup = (Startup) o;
        return Objects.equals(startupId, startup.startupId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(startupId);
    }

    @Override
    public String toString() {
        return "Startup: " + name + " | Funding: $" + funding + " | Participants: " + participants.size();
    }
}
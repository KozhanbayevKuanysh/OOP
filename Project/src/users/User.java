package users;

import enums.Language;
import research.ResearchPaper;
import system.Observer;
import java.io.Serializable;
import java.util.Objects;

public abstract class User implements Serializable, Observer {

    protected String id;
    protected String firstName;
    protected String lastName;
    protected String email;
    protected String password;
    protected Language language;
    protected boolean isActive = true;

    public User(String id, String firstName, String lastName, String email, String password) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.password = password;
        this.language = Language.EN; // default
    }

    public User(String id, String firstName, String lastName, String email, 
                String password, Language language) {
        this(id, firstName, lastName, email, password);
        this.language = language;
    }

    public boolean login(String email, String password) {
        return this.email.equals(email) && this.password.equals(password);
    }

    public void logout() {
        System.out.println(getFullName() + " logged out.");
    }

    public void setLanguage(Language language) {
        this.language = language;
    }

    public Language getLanguage() {
        return language;
    }

    public String getId() {
        return id;
    }

    public String getFullName() {
        return firstName + " " + lastName;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        this.isActive = active;
    }

    @Override
    public void update(ResearchPaper paper, String journalName) {
        System.out.println(getFullName() + " received notification: New paper '" 
                + paper.getTitle() + "' published in " + journalName);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof User)) return false;
        User user = (User) o;
        return Objects.equals(id, user.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "User{" +
                "id='" + id + '\'' +
                ", fullName='" + getFullName() + '\'' +
                ", email='" + email + '\'' +
                ", role=" + this.getClass().getSimpleName() +
                ", active=" + isActive +
                '}';
    }
}
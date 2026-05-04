package models;

import users.Student;
import utils.Logger;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class StudentOrganization implements Serializable {

    private String orgId;
    private String name;
    private String description;
    private List<Student> members = new ArrayList<>();
    private Student head;

    public StudentOrganization(String orgId, String name, String description) {
        this.orgId = orgId;
        this.name = name;
        this.description = description;
    }

    public void addMember(Student student) {
        if (!members.contains(student)) {
            members.add(student);
            Logger.getInstance().log(student.getFullName() + " joined organization " + name);
        }
    }

    public void removeMember(Student student) {
        members.remove(student);
    }

    public void setHead(Student student) {
        if (members.contains(student)) {
            this.head = student;
            Logger.getInstance().log(student.getFullName() + " is now head of " + name);
        }
    }

    public List<Student> getMembers() {
        return new ArrayList<>(members);
    }

    public Student getHead() {
        return head;
    }

    public String getName() {
        return name;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof StudentOrganization)) return false;
        StudentOrganization that = (StudentOrganization) o;
        return Objects.equals(orgId, that.orgId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(orgId);
    }

    @Override
    public String toString() {
        return "StudentOrganization: " + name + " (Members: " + members.size() + ")";
    }
}
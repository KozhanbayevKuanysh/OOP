package lab2.problem5.model;

import java.util.Vector;

public class PersonRegistry {
    private Vector<Person> people = new Vector<>();

    public void addPerson(Person p){
        people.add(p);
    }

    public void removePerson(Person p){
        people.remove(p);
    }

    @Override
    public String toString(){
        String result = "";
        for(Person p : people){
            result += p + "\n";
        }
        return result;
    }
}
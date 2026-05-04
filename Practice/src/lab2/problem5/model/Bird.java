package lab2.problem5.model;

public class Bird extends Animal {
    public Bird(String name, int age){
        super(name, age);
    }

    public String getSound(){
        return "ChikChirik";
    }
}
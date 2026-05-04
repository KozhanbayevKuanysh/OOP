package lab2.problem5.model;

public class Dog extends Animal {
    public Dog(String name, int age){
        super(name, age);
    }

    public String getSound(){
        return "GAV";
    }
}
package lab2.problem5.model;

public class Cat extends Animal {
    public Cat(String name, int age){
        super(name, age);
    }

    public String getSound(){
        return "meow";
    }
}
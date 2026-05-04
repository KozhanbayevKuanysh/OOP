package pr3.animal.app;

import pr3.animal.model.Animal;
import pr3.animal.model.Dog;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        Animal dog1 = new Dog("Rufus", 3, "Labrador");
        Dog dog2 = new Dog("Max", 2, "German Shepherd");

        List<Animal> animals = new ArrayList<>();
        animals.add(dog1);
        animals.add(dog2);
        animals.add(new Dog("Arnaw", 1, "Chihuahua"));

        for (Animal animal : animals) {
            animal.getInfo();
            animal.makeSound();
            animal.eat();
            animal.eat("meat");
            System.out.println("-------------------");
        }
    }
}
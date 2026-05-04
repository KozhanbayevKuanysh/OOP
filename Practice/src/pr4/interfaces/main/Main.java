package pr4.interfaces.main;

import pr4.interfaces.model.*;
import pr4.interfaces.services.Restaurant;

public class Main {
    public static void main(String[] args) {

        Restaurant res = new Restaurant();

        Cat cat1 = new Cat();
        UniStudent student1 = new UniStudent("Kuanysh");

        res.servePizza(cat1);
        res.servePizza(student1);
    }
}
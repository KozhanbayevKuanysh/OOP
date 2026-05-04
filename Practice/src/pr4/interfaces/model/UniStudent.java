package pr4.interfaces.model;

public class UniStudent extends Person implements CanHavePizza, CanHaveRetake, Movable {

    public UniStudent(String name) {
        super(name);
    }

    @Override
    public void eatPizza() {
        System.out.println(name + " is eating pizza");
    }

    @Override
    public void retakeExam() {
        System.out.println(name + " is retaking exdm");
    }

    @Override
    public void move() {
        System.out.println(name + " is moving");
    }

    @Override
    public void dance() {
        System.out.println(name + " is dancing");
    }
}
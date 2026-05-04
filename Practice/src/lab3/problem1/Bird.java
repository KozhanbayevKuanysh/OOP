package lab3.problem1;

public class Bird implements Moveable, Flyable {
    @Override
    public void move() {
        System.out.println("Bird is walking");
    }

    @Override
    public void fly() {
        System.out.println("Bird is flying");
    }
}
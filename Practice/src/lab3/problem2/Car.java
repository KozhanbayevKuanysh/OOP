package lab3.problem2;

public class Car implements AdvancedMoveable {
    @Override
    public void move() {
        System.out.println("Car is moving");
    }

    @Override
    public void run() {
        System.out.println("Car is running fast");
    }

    @Override
    public void stop() {
        System.out.println("Car stopped");
    }
}
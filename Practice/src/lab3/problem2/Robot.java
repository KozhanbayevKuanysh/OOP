package lab3.problem2;

public class Robot implements AdvancedMoveable {
    @Override
    public void move() {
        System.out.println("Robot is walking");
    }

    @Override
    public void run() {
        System.out.println("Robot is running");
    }

    @Override
    public void stop() {
        System.out.println("Robot stopped");
    }
}
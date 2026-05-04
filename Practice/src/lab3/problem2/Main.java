package lab3.problem2;

public class Main {
    public static void main(String[] args) {
        Car car = new Car();
        Robot robot = new Robot();

        car.move();
        car.run();
        car.stop();

        robot.move();
        robot.run();
        robot.stop();
    }
}
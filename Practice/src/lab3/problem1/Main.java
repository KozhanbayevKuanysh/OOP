package lab3.problem1;

public class Main {
    public static void main(String[] args) {
        // Interface example
        Car car = new Car();
        Bird bird = new Bird();

        car.move();
        bird.move();
        bird.fly();

        // Abstract class example
        Dog dog = new Dog("Rex");
        Fish fish = new Fish("Nemo");

        dog.eat();
        dog.move();

        fish.eat();
        fish.move();
    }
}
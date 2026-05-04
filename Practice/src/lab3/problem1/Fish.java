package lab3.problem1;

public class Fish extends Animal {
    public Fish(String name) {
        super(name);
    }

    @Override
    public void move() {
        System.out.println(name + " swims");
    }
}
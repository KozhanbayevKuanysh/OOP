package lab3.problem6;

import lab2.problem5.model.Dog;

public class ImprovedDog extends Dog implements Trainable, Cloneable {

    public ImprovedDog(String name, int age) {
        super(name, age);
    }

    @Override
    public void train() {
        System.out.println(getSound() + " - dog is being trained");
    }

    @Override
    public ImprovedDog clone() {
        try {
            return (ImprovedDog) super.clone();
        } catch (CloneNotSupportedException e) {
            return null;
        }
    }
}
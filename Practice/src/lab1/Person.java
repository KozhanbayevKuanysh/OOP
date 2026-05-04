package lab1;

enum Gender {
    BOY, GIRL
}

public class Person {
    private Gender gender;

    public Person(Gender gender) {
        this.gender = gender;
    }

    public Gender getGender() {
        return gender;
    }

    @Override
    public String toString() {
        return gender.toString();
    }
    public static void main(String[] args) {}
}

package lab1;

import java.util.Vector;

public class DragonLaunch {

    private Vector<Person> people = new Vector<>();

    public void kidnap(Person p) {
        people.add(p);
    }

    public boolean willDragonEatOrNot() {
        int counter = 0;

        for (Person p : people) {
            if (p.getGender() == Gender.BOY) {
                counter++;
            } else {
                if (counter > 0) {
                    counter--;
                } else {
                    counter++;
                }
            }
        }

        return counter > 0;
    }
    public static void main(String[] args) {
    	DragonLaunch dl = new DragonLaunch();
		
		dl.kidnap(new Person(Gender.BOY));
		dl.kidnap(new Person(Gender.BOY));
		dl.kidnap(new Person(Gender.GIRL));
		dl.kidnap(new Person(Gender.GIRL));
		
		System.out.println("Will dragon eat in case BBGG?\n" + dl.willDragonEatOrNot());
		
    }
}

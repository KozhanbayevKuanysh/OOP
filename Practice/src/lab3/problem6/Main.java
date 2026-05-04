package lab3.problem6;

public class Main {
    public static void main(String[] args) {
        ImprovedEmployee e1 = new ImprovedEmployee("Alice", 25, "Developer", 5000);
        ImprovedEmployee e2 = new ImprovedEmployee("Bob", 30, "Manager", 6000);

        System.out.println("Compare: " + e1.compareTo(e2));
        System.out.println("Salary: " + e1.getPaymentAmount());

        ImprovedEmployee cloneE = e1.clone();
        System.out.println("Cloned employee salary: " + cloneE.getSalary());
        
        ImprovedDog dog = new ImprovedDog("Rex", 3);
        dog.train();

        ImprovedDog clonedDog = dog.clone();
        System.out.println("Cloned dog sound: " + clonedDog.getSound());
    }
}
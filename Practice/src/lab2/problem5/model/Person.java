package lab2.problem5.model;

public abstract class Person {
    protected String name;
    protected int age;
    protected Animal pet;

    public Person(String name, int age){
        this.name = name;
        this.age = age;
    }

    public void assignPet(Animal pet){
        this.pet = pet;
    }

    public void removePet(){
        this.pet = null;
    }

    public boolean hasPet(){
        return pet != null;
    }

    public void leavePetWith(Person other){
        if(!hasPet()){
            System.out.println(name + " has no pet.");
            return;
        }

        if(other.hasPet()){
            System.out.println(other.name + " already has a pet.");
            return;
        }

        other.assignPet(pet);
        pet = null;
    }

    public void retrievePetFrom(Person other){
        if(other.pet != null){
            this.pet = other.pet;
            other.pet = null;
        }
    }

    public abstract String getOccupation();

    @Override
    public String toString(){
        return name + " (" + getOccupation() + ") Pet: " + (pet == null ? "None" : pet);
    }
    
    @Override
    public boolean equals(Object o) {
        if(this == o) return true;
        if(o == null || getClass() != o.getClass()) return false;

        Person p = (Person) o;

        return age == p.age && name.equals(p.name);
    }
    
    @Override
    public int hashCode() {
        return name.hashCode() + age;
    }
}
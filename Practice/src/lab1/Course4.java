package lab1;

public class Course4 {
    private String name;
    private String description;
    private int credits;
    private String prerequisite;

    public Course4(String name, String description, int credits, String prerequisite) {
        this.name = name;
        this.description = description;
        this.credits = credits;
        this.prerequisite = prerequisite;
    }
    
    public Course4(String name, String description) {
    	this.name = name;
    	
    }

    @Override
    public String toString() {
        return name + " - " + description + " (" + credits + " credits) and prerequisite: " + prerequisite;
    }

    public String getName() {
        return name;
        
    }
    public static void main(String[] args) {}
}

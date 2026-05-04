package lab3.problem5;

public class Person implements Cloneable {
    private String name;

    public Person(String name) { 
    	this.name = name; 
    	}
    public String getName() { 
    	return name; 
    	}
    public void setName(String n) { 
    	name = n; 
    	}

    @Override
    public String toString() { 
    	return "Person[" + name + "]"; 
    	}

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Person p)) return false;
        return name.equals(p.name);
    }

    @Override 
    public int hashCode() { 
    	return name.hashCode(); 
    	}

    @Override
    public Person clone() {
        try { 
        	return (Person) super.clone(); 
        	}
        catch (CloneNotSupportedException e) {
        	throw new AssertionError(e); 
        	}
    }
}

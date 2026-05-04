package lab2.problem1.partC.model;

import java.util.Objects;

public class Laptop extends Device {
	private int RAM;
	public Laptop (String brand, String model, int year, int RAM){
		super(brand, model, year);
		this.RAM = RAM;
	}
	
	public int getRAM() {
		return RAM;
	}
	public void setRAM(int RAM) {
		this.RAM = RAM;
	}
	
	@Override
	public boolean equals(Object o) {
		if (this == o) return true;
		if (o == null || o.getClass() != getClass()) return false;
		
		Laptop la = (Laptop) o;
		
		return super.equals(o) && RAM == la.RAM;
	}
	
	@Override
	public int hashCode() {
		return Objects.hash(getBrand(), getModel(), getYear(), RAM);
	}
}

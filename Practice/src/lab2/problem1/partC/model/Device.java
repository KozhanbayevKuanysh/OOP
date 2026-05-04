package lab2.problem1.partC.model;

import java.util.Objects;

public class Device {
	private String brand;
	private String model;
	private int year;
	
	public Device (String brand, String model, int year) {
		this.brand = brand;
		this.model = model;
		this.year = year;
	}
	public String getBrand() {
		return brand;
	}
	public String getModel() {
		return model;
	}
	public int getYear() {
		return year;
	}
	
	public void setBrand(String brand) {
		this.brand = brand;
	}
	public void setModel(String model) {
		this.model = model;
	}
	public void setYear(int year) {
		this.year = year;
	}
	
	@Override
	public String toString() {
		return "Brand: " + brand + ", Model: " + model + ", Year: " + year;
	}
	
	@Override
	public boolean equals(Object o) {
		if (this == o) return true;
		if (o == null || o.getClass() != getClass()) return false;
		
		Device dev = (Device) o;
		
		return brand.equals(dev.brand) && model.equals(dev.model) && year == dev.year;
	}
	@Override
	public int hashCode() {
	    return Objects.hash(brand, model, year);
	}
}

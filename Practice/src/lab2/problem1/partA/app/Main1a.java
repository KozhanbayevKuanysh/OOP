package lab2.problem1.partA.app;

import lab2.problem1.partA.model.Cube;
import lab2.problem1.partA.model.Cylinder;
import lab2.problem1.partA.model.Shape3D;
import lab2.problem1.partA.model.Sphere;

public class Main1a {
	public static void main(String args[]) {
		Shape3D c = new Cylinder(3, 5);
		Shape3D b = new Cube(4);
		Shape3D a = new Sphere(5);
		
		System.out.println(c.volume());
		
		System.out.println(c.surfaceArea());
		
		System.out.println(b.volume());
		
		System.out.println(b.surfaceArea());	
		
		System.out.println(a.volume());
		
		System.out.println(a.surfaceArea());
		
	}
}
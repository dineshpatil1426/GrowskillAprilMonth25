package ooops_cancept;

interface Shape {
	double getArea();
}

class Rectangle implements Shape {

	private double length;
	private double width;

	public Rectangle(double Rlength, double Rwidth) {

		this.length = Rlength;
		this.width = Rwidth;
	}

	@Override
	public double getArea() {

		return length * width;
	}
}

class Circle implements Shape {

	private double radius;

	public Circle(double cRadius) {
		this.radius = cRadius;
	}

	@Override
	public double getArea() {

		return Math.PI * radius * radius;
	}

}

class Triangle implements Shape {

	private double base;
	private double height;

	public Triangle(Double tBase, Double tHeight) {
		this.base = tBase;
		this.height = tHeight;
	}

	@Override
	public double getArea() {

		return 0.5 * base * height;
	}

}

public class MainInterfaceClass {

	public static void main(String[] args) {

	}

}

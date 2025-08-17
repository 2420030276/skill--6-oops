package skill6;

class Shape {
	void findArea(int side) {
		int area = side * side;
	System.out.println("Area of Square: " + area);
	}
	
	void findArea(int length, int breadth) {
		int area = length * breadth;
		System.out.println("Area of Rectangle: " + area);
	}
	
	void findArea(double radius) {
		double area = 3.14159 * radius * radius;
	System.out.println("Area of Circle: " + area);
	}
}

public class Threeoverloadedmethods {
public static void main(String[] args) {
		Shape s = new Shape();

	s.findArea(5);
	s.findArea(4, 6);
	s.findArea(3.5);
}
}
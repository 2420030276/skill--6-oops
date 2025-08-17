package skill6;

class Student {
	int id;
	String name;
	int m1,m2,m3;
	int total;
	double average;

	void findTotal() {
		total = m1 + m2 + m3;
	}
	
	void findAverage() {
		average = total / 3.0;
	}
	
	void display() {
		System.out.println("ID: " + id);
		System.out.println("Name: " + name);
		System.out.println("Marks: " + m1 + "," + m2 +" ,"+ m3);
		System.out.println("Total: " + total);
		System.out.println("Percentage: " + average + "%");
	}
}

public class Instancevariableid {
public static void main(String[] args) {
		Student s1 = new Student();
	s1.id = 101;
	s1.name= "Raghu";
	s1.m1 = 78; s1.m2 = 85; s1.m3 = 90;
	s1.findTotal();
	s1.findAverage();
	s1.display();
	
	Student s2 = new Student();
	s2.id = 102;
	s2.name = "Rahul";
	s2.m1 = 88; s2.m2 = 76; s2.m3 = 92;
	s2.findTotal();
	s2.findAverage();
	s2.display();
}
}
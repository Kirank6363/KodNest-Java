package studentManagement;

public class Student {
	String name;
	int roll_number;
	int m1, m2, m3;
	
	
	public Student(String name, int roll_number, int m1, int m2, int m3) {
		this.name = name;
		this.roll_number = roll_number;
		this.m1 = m1;
		this.m2 = m2;
		this.m3 = m3;
		
	}
	
	public int total(int m1,int m2, int m3) {
		
		return m1 + m2 + m3;
	}
	
	public int average(int m1, int m2, int m3) {
		return (m1 + m2 + m3)/3;
	}
	
	public void details() {
		System.out.println("Name: "+name);
		System.out.println("Roll Number: "+roll_number);
		System.out.println("Marks1: "+m1);
		System.out.println("Marks2: "+m2);
		System.out.println("Marks3: "+m3);
		System.out.println("Total: "+total(m1, m2, m3));
		System.out.println("Average: "+average(m1, m2, m3));
		
		
	}

}

package patient;

public class Patient {
	int id;
	String name;
	int age;
	double fee;
	
	
	public Patient() {
		
	}
	
	public Patient(int id, String name, int age, double fee) {
		
		this.id = id;
		this.name = name;
		this.age = age;
		this.fee = fee;
		
	}
	
	public double bill() {
		return fee;
	}
	
	public void details() {
		System.out.println("Id: "+id);
		System.out.println("Name: "+name);
		System.out.println("Age: "+age);
		System.out.println("Bill: "+bill());
	}

}

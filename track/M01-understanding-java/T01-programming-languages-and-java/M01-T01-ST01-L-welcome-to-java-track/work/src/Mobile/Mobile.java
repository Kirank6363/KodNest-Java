package Mobile;

public class Mobile {
	
	String brand;
	String model;
	int ram;
	double price;
	
	//default constructor
	public Mobile() {
		
	}
	
	//parameterized constructor
	public Mobile(String brand, String model, int ram, double price) {
		this.brand = brand;
		this.model = model;
		this.ram = ram;
		this.price = price;
	}
	
	public void display(String brand, String model) {
		System.out.println("Brand: "+brand);
		System.out.println("Model: "+model);
		
	}
	
	public void display(String brand, String model, double price) {
		System.out.println("Brand: "+brand);
		System.out.println("Model: "+model);
		System.out.println("Price: "+price);
	}
	
	public void display() {
		System.out.println("Brand: "+brand);
		System.out.println("Model: "+model);
		System.out.println("Ram: "+ram);
		System.out.println("Price: "+price);
	}
}

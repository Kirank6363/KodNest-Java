package car;

public class Car {
	
	String brand;
	String model;
	double price;
	String year;
	
	//default constructor
	public Car() {
		
	}
	
	//parameterized constructor
	public Car(String model, String brand, double price, String year) {
		this.model = model;
		this.brand = brand;
		this.price = price;
		this.year  =  year;
		
		
				
	}
	
	public double discountPrice(double discount) {
		return price - discount;
	}
	
	public void displayDetails() {
		System.out.println("Brand: "+brand);
		System.out.println("Model: "+model);
		System.out.println("Price: "+price);
		System.out.println("Manufacturing Year: "+ year);
	}
	

}

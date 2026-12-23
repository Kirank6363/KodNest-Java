package product;

public class Product {
	
	int id;
	String name;
	double price;
	int quantity;
	
	double discount;
	
	public Product(int id, String name, double price, int quantity, double discount) {
		this.id = id;
		this.name = name;
		this.price = price;
		this.quantity = quantity;
		this.discount = discount;
	}
	
	public double totalPrice() {
		return price * quantity;
	}
	
	public double withoutDiscount(double discount) {
		return totalPrice();
	}
	
	public double withDiscount(double discount) {
		return totalPrice() - discount;
	}
	
	public void details() {
		System.out.println("Name: "+name);
		System.out.println("Price: "+price);
		System.out.println("Quantity: "+quantity);
		System.out.println("Total Price: "+totalPrice());
		System.out.println("Price without discount: "+withoutDiscount(price));
		System.out.println("Price with discount: "+withDiscount(price));
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}

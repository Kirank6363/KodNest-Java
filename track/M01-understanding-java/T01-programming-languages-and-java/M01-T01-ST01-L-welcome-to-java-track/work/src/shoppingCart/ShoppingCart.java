package shoppingCart;

public class ShoppingCart {
	
	String name;
	double price;
	int quantity;
	
	public ShoppingCart(String name, double price, int quantity) {
		this.name = name;
		this.price = price;
		this.quantity = quantity;
	}
	
	
	public double totalPrice(double price, int quantity) {
		return price * quantity;
	}
	
	public double totalPrice() {
		return price * quantity;
	}
	
	public void details() {
		System.out.println("Name: "+name);
		System.out.println("Price: "+price);
		System.out.println("Quantity: "+quantity);
		System.out.println("Total Price: "+totalPrice());
		
	}
	
	
	
	
	
	
	
	
	
	
	

}

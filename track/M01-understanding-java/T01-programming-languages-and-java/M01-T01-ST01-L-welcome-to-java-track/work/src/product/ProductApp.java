package product;

public class ProductApp {
	public static void main(String[] args) {
		
		Product p1 = new Product(1, "Electronics", 230, 2, 20);
		
		
		p1.details();
		
		System.out.println("____________________");
		
		Product p2= new Product(2, "Washing machine", 30000, 2, 1500);
		
		p2.details();
	}
	

}

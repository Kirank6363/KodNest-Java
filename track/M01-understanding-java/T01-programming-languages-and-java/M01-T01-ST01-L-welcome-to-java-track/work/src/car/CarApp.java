package car;

public class CarApp {
	public static void main(String[] args) {
		
		Car c = new Car("Punch", "Tata", 5000000, "2026");
		
		Car car2 = new Car();
		
		
		c.displayDetails();
		System.out.println("Price after deducting discount amount: "+c.discountPrice(20000));
		
		System.out.println();
		
		System.out.println("_________________Second Car_______________");
		
		
		car2.brand = "Tata";
		car2.model = "Defender";
		car2.price = 900000;
		car2.year = "2025";
		
		
		car2.displayDetails();
		System.out.println("Discounted price: "+car2.discountPrice(30000));;
		
		
		
	}
}

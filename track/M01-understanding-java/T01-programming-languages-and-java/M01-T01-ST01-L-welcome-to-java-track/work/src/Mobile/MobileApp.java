package Mobile;

public class MobileApp {
	
	public static void main(String[] args) {
		
		
		//CALLING PARAMETIZED CONSTRUCTOR
		Mobile m1 = new Mobile("Nokia", "n1", 34, 5000);
		
		//CALLING OVERLOADED METHOD
		m1.display();
		
		System.out.println("------------------------");
		
		//CALLING DEFAULT CONSTRUCTOR
		Mobile m2 = new Mobile();
		
		m2.brand = "Samsung";
		m2.model = "A35";
		
		//CALLING SECOND OVERLOADED METHOD
		m2.display(m2.brand, m2.model);
		
	}

}

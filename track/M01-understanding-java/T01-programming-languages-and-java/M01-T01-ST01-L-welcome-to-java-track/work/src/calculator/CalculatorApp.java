package calculator;

public class CalculatorApp {
	public static void main(String[] args) {
		Calculator c = new Calculator();
		
		System.out.println(c.add(2, 5));
		System.out.println(c.add(2, 5, 3));
		System.out.println(c.add(2.2, 5));
		System.out.println(c.subtract(20, 5));
		System.out.println(c.multiplication(2, 5));
		System.out.println(c.division(20, 5));
		
		
	}

}

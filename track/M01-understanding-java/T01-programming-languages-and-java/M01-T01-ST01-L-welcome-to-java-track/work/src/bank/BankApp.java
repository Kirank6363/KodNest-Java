package bank;


public class BankApp {
	
	public static void main(String[] args) {
		
		BankAccount b1 = new BankAccount("ehgq3528", "Kiran", 50000);
		BankAccount b2 = new BankAccount("dgeg44g", "Akash", 30000);
		
		b1.deposit(20000);
		b1.withdraw(80000);
		
		b2.withdraw(20000);
		b2.deposit(50000);
		
		b1.displayBalance();
		b2.displayBalance();
		
		
	}

}

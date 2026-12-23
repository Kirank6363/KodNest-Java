package bank;

public class BankAccount {
	
	private String accNumber;
	private String accHolderName;
	private double balance;
	
	
	public BankAccount(String acc_number, String acc_holder_name, double balance) {
		this.accNumber = acc_number;
		this.accHolderName = acc_holder_name;
		this.balance = balance;
	}
	
	
	public double deposit(double amount) {
		if(amount > 0) {
			balance =  balance + amount;
			return balance;
		}
		return balance;
	}
	
	public double withdraw(double amount) {
		if(amount <= balance && amount > 0 ) {
		 balance =  balance - amount;
		 return balance;
		}
		return balance;
	}
	
	public void displayBalance() {
		System.out.println("Balance: "+balance);
	}
}

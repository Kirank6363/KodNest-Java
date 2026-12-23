package library;

public class Library {
	
	int bookId;
	String bookName;
	String author;
	double price;
	int quantity;
	
	public Library(int bookId, String bookName, String author, double price, int quantity) {
		
		this.bookId = bookId;
		this.bookName = bookName;
		this.author = author;
		this.price = price;
		this.quantity = quantity;
	}
	
	public double totalPrice() {
		return quantity * price;
	}
	 
	
	public void bookDetails() {
		System.out.println("Book ID: "+bookId);
		System.out.println("Book Name: "+bookName);
		System.out.println("Author Name: "+author);
		System.out.println("Price: "+price);
		System.out.println("Total quantity: "+quantity);
		System.out.println("Total Price: "+totalPrice());
		
	}
	

}

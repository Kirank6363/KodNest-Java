package library;

public class LibraryApp {
	
	public static void main(String[] args) {
		
		Library l1 = new Library(1, "The silent Patient ", "Alex Michaelides", 200, 2);
		Library l2 = new Library(2, "The Bell Jar ", "Sylvia Plath", 300, 1);
		Library l3 = new Library(3, "The thousand splendid suns ", "Khaled Hosseini", 400, 3);
		
		
		l1.bookDetails();
		
		System.out.println("______________________________________");
		
		l2.bookDetails();
		
		System.out.println("____________________________________________");
		
		l3.bookDetails();
		
	}
	
}

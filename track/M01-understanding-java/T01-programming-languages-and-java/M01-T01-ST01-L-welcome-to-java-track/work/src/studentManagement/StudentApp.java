package studentManagement;

public class StudentApp {
	
	public static void main(String[] args) {
		
		Student s1= new Student("Kiran", 1, 30, 40, 50);
		Student s2= new Student("Nageswari", 1, 40, 50, 49);
		
		
		s1.details();
		System.out.println("------------------------");
		s2.details();
	}

}

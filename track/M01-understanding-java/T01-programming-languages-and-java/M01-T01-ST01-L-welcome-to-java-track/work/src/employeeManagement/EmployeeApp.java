package employeeManagement;


public class EmployeeApp {
	
	public static void main(String[] args) {

		
		Employee e1= new Employee();
		Employee e2= new Employee(1, "Kiran");
		Employee e3= new Employee(2, "Mamta", 55000);
		
		e1.details();
		System.out.println("============");
		e2.details();
		System.out.println("============");
		e3.details();
	}

}

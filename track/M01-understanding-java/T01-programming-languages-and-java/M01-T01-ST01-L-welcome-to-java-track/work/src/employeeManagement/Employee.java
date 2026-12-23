package employeeManagement;

public class Employee {
	int emp_id;
	String name;
	double salary;
	
	
	public Employee() {
		this.emp_id = 0;
		this.name = "Unknown";
		this.salary = 0.0;
		
	}
	public Employee(int emp_id, String name) {
		this.emp_id = emp_id;
		this.name = name;
	}
	
	public Employee(int emp_id, String name, double salary) {
		this.emp_id = emp_id;
		this.name = name;
		this.salary = salary;
	}
	
	public double annualSalary(double salary) {
		return salary * 12;
	}
	
	public void details() {
		
		System.out.println("ID: : "+emp_id);
		System.out.println("Name: "+name);
		System.out.println("Salary: "+salary);
		System.out.println("Annual Salary: "+annualSalary(salary));
	}
	

}

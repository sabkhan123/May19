package objects_java;

public class Employee {
	
	// Variables
	
	String ename;
	int eid;
	int eage;
	String designation;
	int salary;
	
	// Methods
	
	void bonus() {
		System.out.println(ename);
		System.out.println(eid);
		System.out.println(eage);
		System.out.println(designation);
		System.out.println(salary);
		
		}
	

	public static void main(String[] args) {   // Main method
		
		Employee emp = new Employee();
		emp.ename = "Salim";
		emp.eid = 101;
		emp.eage = 27;
		emp.designation = "Tester";
		emp.salary = 1000;
		emp.bonus();
		
		
		Employee emp2 = new Employee();
		emp.ename = "Rajesh";
		emp.eid = 102;
		emp.eage = 28;
		emp.designation = "Master";
		emp.salary = 100;
		emp.bonus();

	}

}

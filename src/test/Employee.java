package test;

public class Employee {
	String name;
	int empId;
	double salary;
	
	Employee(){  //no args constructor
		
	}
	Employee(String name,int empId, double salary){
		
		this.name=name;
		this.empId=empId;
		this.salary=salary;
		
	}
	
	public static void main(String[]args) {
		Employee emp1=new Employee("Ishara",33,7.888);
		System.out.println(emp1.name);
		System.out.println(emp1.empId);
		System.out.println(emp1.salary);
		System.out.println(emp1);
		
		
		
		
		
	}
	@Override
	public String toString() {
		return "Employee [name=" + name + ", empId=" + empId + ", salary=" + salary + "]";
	}

	
	
}

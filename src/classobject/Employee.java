package classobject;

public class Employee {
	String empName;
	int empId;
	int salary;
	//default constructor
	Employee(){
		
	}
	//Parameterised constructor
	Employee(int empId,String empName,int salary){
		this.empId=empId;
		this.empName=empName;
		this.salary=salary;
	}
	
	
	//method
	
	void calculateSalary(int noofExp){
		System.out.println("per annum salary : "+noofExp*2);
		
		
	}
	@Override
	public String toString() {
		return "Employee [empName=" + empName + ", empId=" + empId + ", salary=" + salary + "]";
	}
	

}

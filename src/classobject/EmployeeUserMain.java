package classobject;

public class EmployeeUserMain {

	public static void main(String[] args) {
	 
		Employee employee1 = new Employee();
		System.out.println(employee1.empName +" "+employee1.salary);

		Employee employee2 = new Employee(101,"ishara",400);
		System.out.println(employee2.empName +" "+employee2.salary);
		
		Employee employee3 = new Employee(101,"Amit",400);
		System.out.println(employee3.empId+ " " +employee3.empName +" "+employee3.salary);
		//i want all attributes of employee3
		System.out.println(employee3);//it will call a method toString() in Employee
		
		

	}

}

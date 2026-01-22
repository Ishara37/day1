package encapsulation;

public class EmployeeMain1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		Employee employee1=new Employee(101,"aryan","test");
		//employee1.name="yuwraj";
		//employee1.password="test1";//direct modification
		//System.out.println(employee1.name); you cannot get it directly
		
		employee1.setName("Ishara");
		System.out.println(employee1.getName());
		
		employee1.setPassword("test2");
		System.out.println(employee1.getPassword());
		
		// i want to modify employeeid
		
		employee1.setEmpid(102);
		System.out.println(employee1.getEmpid());
		employee1.setEmpid(-100);
		System.out.println(employee1.getEmpid());
		
	}

}

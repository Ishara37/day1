package encapsulation;
//private is one out of 4 access modifier public/protected/default

public class Employee {
	private int empid;
	private String name;//could be modified indirectly
	private String password;
	
	
	public Employee() {
		super();//every class is child of object class
		
	}


	public Employee(int empid, String name, String password) {
		super();
		this.empid = empid;
		this.name = name;
		this.password = password;
	}


	public int getEmpid() {
		return empid;
	}


	public void setEmpid(int empid) {
		if(empid>0) {
			this.empid = empid;
		}
		else {
			System.out.println("Id cannot be negative or zero Enter valid Id");
		}
		
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public String getPassword() { //if i comment this method no one will be able to modify password
	return password;
}


	public void setPassword(String password) {
		this.password = password;
	}
	
	
	

}

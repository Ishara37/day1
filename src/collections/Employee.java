package collections;

public class Employee implements Comparable <Employee>{
private	int empid;//make private to follow encapsulation
private 	String name;
private 	int salary;

public Employee() {
	super();
	// TODO Auto-generated constructor stub
}

public Employee(int empid, String name, int salary) {//constructor parameterised
	super();
	this.empid = empid;
	this.name = name;
	this.salary = salary;
}

public int getEmpid() {
	return empid;
}
public void setEmpid(int empid) {
	this.empid = empid;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public int getSalary() {
	return salary;
}
public void setSalary(int salary) {
	this.salary = salary;
}

@Override
public String toString() {
	return "Employee [empid=" + empid + ", name=" + name + ", salary=" + salary + "]";
}

@Override
public int compareTo(Employee o) {
	// TODO Auto-generated method stub
	//return this.salary-o.salary;//ascending
	return o.salary - this.salary; //descending
	
}
 



}


package sets;
import sets.Employee;
import java.util.Set;
import java.util.TreeSet;

public class TreeSetDemoDog {

	public static void main(String[] args) {
		Set<Employee> setOfEmployee =new TreeSet<>();
	 
		Employee emp1= new Employee(105,"Ishara",400000);
		Employee emp2= new Employee(106,"Amit",4000);
		Employee emp3=new Employee(107,"Subodh",70000);
		
		setOfEmployee.add(emp1);
		setOfEmployee.add(emp2);
		setOfEmployee.add(emp3);
		System.out.println(setOfEmployee);
		
		Set<Employee> setOfEmployee2 = new TreeSet<>(new SortByEmpIDComparator());

		setOfEmployee2.add(emp1);
		setOfEmployee2.add(emp2);
		setOfEmployee2.add(emp3);

		System.out.println(setOfEmployee2);

		

	}

}

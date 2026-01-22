package sets;

import collections.Employee;

public class HashCodeDemo1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Employee emp1=new Employee(101,"Ishara",4000);
		System.out.println(emp1.hashCode());
		
		Employee emp2=new Employee(101,"Ishara",4000);
		System.out.println(emp2.hashCode());
		
		

	}

}

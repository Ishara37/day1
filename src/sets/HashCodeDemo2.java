package sets;

import collections.Employee;

public class HashCodeDemo2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Employee emp1=new Employee(101,"Ishara",4000);
		System.out.println(emp1.hashCode());

		Employee emp2=new Employee(101,"Ishara",4000);
		System.out.println(emp2.hashCode());

		//Integers are having same hashcode

		Integer i1=new Integer(100);
		Integer i2=new Integer(10);
		System.out.println(i1.hashCode());
		System.out.println(i2.hashCode());

		//sometimes two objects can have same hash code(rarely this can happen)

		String str1=new String("Amit");
		System.out.println(str1.hashCode());
		Integer i3=new Integer(2044535);
		System.out.println(i3.hashCode());

	}


}

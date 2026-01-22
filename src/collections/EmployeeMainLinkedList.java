package collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

public class EmployeeMainLinkedList {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Employee emp1= new Employee(105,"Ishara",400000);
		Employee emp2= new Employee(106,"Amit",400000);
		Employee emp3=new Employee(107,"Subodh",70000);
		
		List<Employee> listofEmployees=new LinkedList<>();//List is interface and LinkedList is implementation
		listofEmployees.add(emp1);
		listofEmployees.add(emp2);
		listofEmployees.add(emp3);
		
		System.out.println(listofEmployees);
		
		System.out.println("Iteration for each");
		
		for(Employee emp:listofEmployees) {
			System.out.println(emp);
		
		}
		
		Collections.sort(listofEmployees);//uses default sorting comparable one
		System.out.println(listofEmployees);
		
		//sort By Name
		Collections.sort(listofEmployees,new SortByNameComparator());
		System.out.println(listofEmployees);
		
		//sort By ID
		Collections.sort(listofEmployees,new SortByIDComparator());
		System.out.println(listofEmployees);
		
		
	}

}

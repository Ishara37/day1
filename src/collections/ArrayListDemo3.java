package collections;
//iteration === to access each element individually

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ArrayListDemo3 {

	public static void main(String[] args) {
		
	List <Integer>alist1=new ArrayList<>();//object List can 

	 
		//add some elements
		alist1.add(10);
		alist1.add(50);
		alist1.add(30);
		alist1.add(10);
       //Iterate using forEach Loop
		for(Integer element:alist1) {
			System.out.println(element);
			
		}
		System.out.println("using for loop");
		//Iterate using for Loop
		for(int i=0;i<alist1.size();i++) {
			System.out.println(alist1.get(i));
		}
		
		System.out.println("using iterator");
		Iterator<Integer> itr=alist1.iterator();	
		while(itr.hasNext()) {
			System.out.println(itr.next());
			
		}
 
		
		 

	}

}

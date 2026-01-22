package sets;
//iteration (classical for loop can not be used)
//How to create hashsets and how to iterate

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class HashSetDemo2 {

	public static void main(String[] args) {
Set <Integer>set1=new HashSet<>();
		
		// add some elements
		//set is unordered
		set1.add(10);
		set1.add(90);
		set1.add(40);
		set1.add(100);
		set1.add(10);//no duplicate
	//	System.out.println(set1);
		for(Integer i:set1) {
			System.out.println(i);
		}
		//iterator
		System.out.println("using iterator");
		Iterator<Integer> itr=set1.iterator();	
		while(itr.hasNext()) {
			System.out.println(itr.next());
			
		}
 
		
		
		

	}

}

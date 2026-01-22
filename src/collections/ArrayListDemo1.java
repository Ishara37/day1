package collections;
//<> is called generics 
//generics is used for type safety
//

import java.util.ArrayList;
import java.util.List;

public class ArrayListDemo1 {

	public static void main(String[] args) {
		// create an empty ArrayList
	//	ArrayList <Integer>alist1=new ArrayList<>();//object

		List <Integer>alist1=new ArrayList<>();//object List can 
		
		System.out.println(alist1.size());
		
		//add some elements
		alist1.add(10);
		alist1.add(50);
		alist1.add(30);
		alist1.add(10);
//		alist1.add("Ishara");//not allowed
		
		
		//print the modified arraylist

		System.out.println(alist1.size());
		System.out.println(alist1);
		//create other arraylist
		
		ArrayList<String> alist2 =new ArrayList<>();
		alist2.add("Ishara");
		alist2.add("Amit");
		alist2.add("Ishara");
		alist2.add("Prabhat");
		System.out.println(alist2);
		
		
		//alist2.add(10);//not allowed
		
		System.out.println(alist2);
		
		








	}

}

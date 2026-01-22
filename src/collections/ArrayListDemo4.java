package collections;

import java.util.ArrayList;

public class ArrayListDemo4 {

	public static void main(String[] args) {
		ArrayList arr=new ArrayList() ;
		
		arr.add("Dog");
		arr.add("cat");
		arr.add("cow");
		arr.add("Donkey");
		arr.add("Monkey");//Duplicate allowed
		arr.add("Monkey");
		System.out.println(arr);
		System.out.println(arr.size());
			
		
		

	}

}

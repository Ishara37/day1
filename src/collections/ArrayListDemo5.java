package collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ArrayListDemo5 {

	public static void main(String[] args) {
		List <Integer>alist1= new ArrayList<>();
		alist1.add(10);
		alist1.add(50);
		alist1.add(30);
		alist1.add(10);
		
		Collections.sort(alist1);
		System.out.println(alist1);
		
		ArrayList<String> alist2 =new ArrayList<>();
		alist2.add("Ishara");
		alist2.add("Amit");
		alist2.add("Ishara");
		alist2.add("Prabhat");

		Collections.sort(alist2);
		System.out.println(alist2);
		
		
        

	}

}

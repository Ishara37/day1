package sets;
import java.util.ArrayList;

//LinkedHashSet maintain order
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

public class LinkedHashSetDemo6 {

	public static void main(String[] args) {
Set <Integer>set1=new LinkedHashSet<>();
		
		// add some elements
		//set is unordered
		set1.add(10);
		set1.add(90);
		set1.add(40);
		set1.add(100);
		set1.add(10);//no duplicate
		System.out.println(set1);
		 

	}

}

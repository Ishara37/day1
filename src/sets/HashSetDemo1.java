package sets;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class HashSetDemo1 {

	public static void main(String[] args) {
Set <Integer>set1=new HashSet<>();
		
		System.out.println(set1.size());
		System.out.println(set1);
		
		// add some elements
		//set is unordered
		set1.add(10);
		set1.add(90);
		set1.add(40);
		set1.add(100);
		set1.add(10);//no duplicate
		System.out.println(set1);
		
		Set<String> set2 =new HashSet<>();
	
		set2.add("Ishara");
		set2.add("Amit");
		set2.add("Ishara");
		set2.add("Prabhat");
		System.out.println(set2);
		

	}

}

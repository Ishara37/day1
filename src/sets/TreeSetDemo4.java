package sets;


import java.util.Set;
import java.util.TreeSet;

public class TreeSetDemo4 {

	public static void main(String[] args) {
Set <Integer>set1=new TreeSet<>();
		
		// add some elements
		set1.add(10);
		set1.add(90);
		set1.add(40);
		set1.add(100);
		set1.add(10);//no duplicate
		System.out.println(set1+"this is ascending");
		
		
		Set <Integer>set2=new TreeSet<>(new SortDescendingComparator());
		set2.add(10);
		set2.add(90);
		set2.add(40);
		set2.add(100);
		set2.add(10);//no duplicate
		System.out.println(set2+ "this is descending");
		
		

	}

}

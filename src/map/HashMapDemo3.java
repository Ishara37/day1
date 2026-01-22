package map;

import java.util.HashMap;
import java.util.Map;

public class HashMapDemo3 {

	public static void main(String[] args) {
		Map<String,Integer> mapos=new HashMap<String,Integer>();
		//put method to put value
		mapos.put("Apple", 14);//Entry
		mapos.put("Banana", 17);
		mapos.put("Grapes", 16);
		mapos.put("Blueberry", 17);
		mapos.put("blueberry", 18);
		mapos.put("Blueberry", 22);
		
		System.out.println(mapos);
		
		//get value using key get
		
		Integer result=mapos.get("Banana");
		System.out.println(result);
		
		System.out.println(mapos.get("Banana"));//17
		System.out.println(mapos.get("pineapple"));//null
		
	
		
		//check key  contains
		
	Boolean	check=mapos.containsKey("mango");
	System.out.println(check);
	
	Boolean value1 =mapos.containsValue(14);
	System.out.println(value1);
	
	//Iteration
	
	
	
		
		
		
		

	}

}

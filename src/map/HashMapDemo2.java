package map;

import java.util.HashMap;
//Iterating a map
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class HashMapDemo2 {

	public static void main(String[] args) {
		
		Map<String,Integer> mapos=new HashMap<String,Integer>();
		
		mapos.put("Apple", 14);//Entry
		mapos.put("Banana", 17);
		mapos.put("Grapes", 16);
		mapos.put("Blueberry", 17);
		mapos.put("blueberry", 18);
		mapos.put("Blueberry", 22);
		
		Set<Entry<String,Integer>> seOfEnteries=mapos.entrySet();
		
		for(Entry <String,Integer> entry:seOfEnteries) {
	//		System.out.println(entry);
			
			System.out.println(entry.getKey()+" "+entry.getValue());
			
		}
		
		 
	//how to get all keys
	//	Set<String> setOfKeys =mapos.keySet();	
	//	System.out.println(setOfKeys);
		System.out.println(mapos.keySet());
		System.out.println(mapos.values());
		
	
		
		
		
		

	}

}

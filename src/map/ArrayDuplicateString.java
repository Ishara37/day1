package map;

import java.util.HashMap;
import java.util.Map;

public class ArrayDuplicateString {

	public static void main(String[] args) {
		
		String arr[]= {"Ishara","Jina","Amit","Ishara","Jina","Amit","Amit","Prabhat","Prabhat"};
		
		HashMap<String,Integer>countMap=new HashMap<>();
		
		for (String name:arr) {
			countMap.put(name, countMap.getOrDefault(name, 0)+1);
			
		}
		for(Map.Entry<String,Integer> entry:countMap.entrySet()) {
			if(entry.getValue()>1) {
			
		
			System.out.println("Value : "+entry.getKey());
			System.out.println("Duplicate frequency: "+entry.getValue());
			}
			
		}
		
	
	}

}

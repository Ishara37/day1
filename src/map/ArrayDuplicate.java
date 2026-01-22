package map;

import java.util.HashMap;
import java.util.Map;

public class ArrayDuplicate {

	public static void main(String[] args) {
		
		int arr[]= {1,2,3,4,1,3,5,5,5,7,7,1,1};
		
		HashMap<Integer,Integer>countMap=new HashMap<>();
		
		for (int num:arr) {
			countMap.put(num, countMap.getOrDefault(num, 0)+1);
			
		}
		for(Map.Entry<Integer,Integer> entry:countMap.entrySet()) {
			if(entry.getValue()>1) {
			
		
			System.out.println("Value : "+entry.getKey());
			System.out.println("Duplicate frequency: "+entry.getValue());
			}
			
		}
		
	
	}

}

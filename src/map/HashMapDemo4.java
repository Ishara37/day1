package map;

import java.util.HashMap;

//count frequency of each character using HashMap

public class HashMapDemo4 {

	public static void main(String[] args) {
		
		String str="programming";
		
		HashMap<Character,Integer>freq=new HashMap<>();
		
		for(char c:str.toCharArray()) {
			freq.put(c, freq.getOrDefault(c, 0)+1 );
		}
		
		
		System.out.println(freq);
		
		
		

	}

}

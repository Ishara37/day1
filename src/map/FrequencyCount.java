package map;

import java.util.HashMap;

public class FrequencyCount {

	public static void main(String[] args) {
		String str="Ishara";
		
		HashMap<Character,Integer> freq=new HashMap<>();
		
		for(char c:str.toCharArray()) {
			freq.put(c, freq.getOrDefault(c, 0)+1 );
		}
		System.out.println(freq);

	}

}

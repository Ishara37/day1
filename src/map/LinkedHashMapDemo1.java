package map;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
//it guarantee the order on the basis of keys

public class LinkedHashMapDemo1 {
		public static void main(String[] args) {
			
			Map<String,String> map1= new LinkedHashMap<>(); //map1 is remote control//empty
			
			System.out.println(map1);
			
			map1.put("ssnoo3","Ishara");
			map1.put("ssnoo9","Amit");
			map1.put("ssnoo7","Prabhat");
			map1.put("ssnoo7","Bhoomi");//update
			map1.put("ssnoo6","Bhoomi");
			
			System.out.println(map1);
		

	}

}

package string;

public class StringDemo3 {

	public static void main(String[] args) {
		
		String str2="Aryan";
		System.out.println(str2.length());
		System.out.println(str2.substring(0));//including 0 index include all
		System.out.println(str2.substring(1));
		System.out.println(str2.substring(2));
		System.out.println(str2.substring(3));
		System.out.println(str2.substring(4));
		
		
		//first index is included but last is excluded i.e end index-1
		
		
		System.out.println(str2.substring(0,3));
		System.out.println(str2.substring(0,5));
		System.out.println(str2.substring(0,0));
	//	System.out.println(str2.substring(0,7)); limit exceed (Exception)
		
		System.out.println(str2.contains("an"));//true
		System.out.println(str2.contains("N"));//false
		System.out.println(str2.contains("rn"));//false
		
		//if we do not want case sensitive search
		System.out.println(str2.toLowerCase().contains("ar"));
		
		

	}

}

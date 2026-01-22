package string;
//operation + will be performed from left to right
//any data type added with string is string
public class Stringdemo1 {
	public static void main(String[]args) {
		//how to create String(2 ways)
		
		String str1=new String("Amit");//way1===>here String will go to heap memory area
		String str2=new String("Ishara");
		String str3=new String("Ishara");
		
		//way 2====>String will go to String pool or intern pool area which does not allow duplicates
		String str5="Aryan";
		String str4=" Aryan";
		
		System.out.println(str2+" sujan");
		System.out.println(2+3+str2+" sujan");
		
		System.out.println(2+3+str2+" sujan"+2+3);
		System.out.println(2+3+str2+2+3);
		
		System.out.println(2+"3");
		System.out.println("2"+3);
		
		
		
		
	}

}

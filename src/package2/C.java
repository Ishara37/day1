package package2;

import package1.A;

public class C {
		
		public static void main(String[]args) {
			A obj=new A();
			
		//	System.out.println(obj.p);//private error
			//System.out.println(obj.q);//outside package access
			//System.out.println(obj.r);//C is not a child A
			System.out.println(obj.s);
		}
	
		
	}
	



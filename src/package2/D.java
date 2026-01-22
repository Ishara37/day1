package package2;

import package1.A;

public class D  extends A{
	public static void main(String[]args) {
		A obj=new A();
		D obj1 =new D();
		
	//	System.out.println(obj.p);//private error
		//System.out.println(obj.q);//outside package access
		System.out.println(obj1.r);
		System.out.println(obj.s);
	}

	
}





package fundamentals;

public class MethodsDemo1 {

	public static void main(String[] args) {
	//	int a=10;
	//	int b=20;
	//	int sum=a+b;
		sum(3,4); //calling a method
		
		//calling non STATIC METHOD USING OBJECT OF CLASS
		MethodsDemo1 obj=new MethodsDemo1();
		obj.mul(9,8);
		/*
		 * //int x=2; int y=5; int mul=x*y;
		 */
		 

	}
	//method defini
	static void sum(int num1,int num2){
		int sum=num1+num2;
		System.out.println(sum);
	}
	//method defination
	void mul(int num1,int num2){
		int mul=num1+num2;
		System.out.println(mul);
	}
}

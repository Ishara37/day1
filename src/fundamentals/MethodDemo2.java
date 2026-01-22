package fundamentals;
//return type
//main needed the result square of sum of two numbers 
public class MethodDemo2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		MethodsDemo1 obj=new MethodsDemo1();
		obj.mul(9,8);
		int result =sum(3,9);
		int finalresult=result*result;
		System.out.println(finalresult);
		
		 

	}
	//method defini
	static int sum(int num1,int num2){
		int sum=num1+num2;
		 return sum;
	}
	//method defination
	void mul(int num1,int num2){
		int mul=num1*num2;
		System.out.println(mul);

	}

}

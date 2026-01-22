package fundamentals;
//+,-,%,>,<,>=,
//=(assignment operator),==(comparison operator)
public class OperatorsDemo {

	public static void main(String[] args) {
		int no1=10;
		int no2=4;
		int no3=11;
		System.out.println(no1%no2);//2
		System.out.println(10%10);//0
		System.out.println(10%11);//10
		
		if(no1%2==0) {
			System.out.println("is even");
		}
		else {
			System.out.println("is odd");
		}
		
System.out.println(no1<no2);//false
System.out.println(no1>no2);//true
System.out.println(no3<=no1);

	}

}

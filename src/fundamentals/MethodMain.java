package fundamentals;

public class MethodMain {

	public static void main(String[] args) {
		int [] arry= {3,4,5,9,11};
		 
int arrays=CollectionMethods.ArraySmall(arry);
System.out.println("The smallest array is : "+ arrays);


boolean isprime=CollectionMethods.CheckPrime1(5);
System.out.println("Given number is prime true or false : "+ isprime);


	
	CollectionMethods obj=new CollectionMethods();
	 boolean prime2=obj.CheckPrime(7);
	 System.out.println("Given number is prime true or false : "+ prime2);
}
}
	 

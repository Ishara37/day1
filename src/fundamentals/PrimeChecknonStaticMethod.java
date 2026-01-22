package fundamentals;

public class PrimeChecknonStaticMethod {

	public static void main(String[] args) {
		PrimeChecknonStaticMethod num=new PrimeChecknonStaticMethod();
		boolean result =num.CheckPrime(3);
		System.out.println(result);
		 
}

 boolean CheckPrime(int num1) {
	if(num1<=1) {
		return false;
		
	}
	for(int i=2;i<num1;i++) {
		if(num1%i==0) {
			return false;
		}
	 
		
	}
	return true;
	
}

}

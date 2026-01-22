package fundamentals;
//check if given no is prime or not (using static method)

public class PrimeCheckMethod {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		CheckPrime(8);
		System.out.println(CheckPrime(8));
	}
	
	static boolean CheckPrime(int num1) {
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

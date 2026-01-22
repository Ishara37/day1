package fundamentals;

public class CollectionMethods {
	
	static void ArraySmall1(int arr[]) {
		int smallArr=arr[0];
		
		for(int i=1;i<arr.length;i++) {
			if(arr[i]<smallArr) {
				
				smallArr=arr[i];
				
			}
		
	}
		
		 
	}
	static boolean CheckPrime1(int num1) {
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
	static int ArraySmall(int arr[]) {
		int smallArr=arr[0];
		
		for(int i=1;i<arr.length;i++) {
			if(arr[i]<smallArr) {
				
				smallArr=arr[i];
				
			}
		
		
	}
		return smallArr;
}
}

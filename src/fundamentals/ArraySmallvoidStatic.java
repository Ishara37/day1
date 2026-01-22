package fundamentals;

public class ArraySmallvoidStatic {

	public static void main(String[] args) {
		int [] arr= {3,4,5,9,11};
 
		ArraySmall(arr);
		 
		
	}

	static void ArraySmall(int arr[]) {
		int smallArr=arr[0];
		
		for(int i=1;i<arr.length;i++) {
			if(arr[i]<smallArr) {
				
				smallArr=arr[i];
				
			}
			 
		
		
		
	}
System.out.println("The smallest array is : "+smallArr);
		 
	}

}

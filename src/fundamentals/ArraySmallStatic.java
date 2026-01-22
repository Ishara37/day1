package fundamentals;

public class ArraySmallStatic {

	public static void main(String[] args) {
		int [] arr= {3,4,5,9,11};
		int smallest=ArraySmall(arr);
		
		System.out.println("Smallest element: " + smallest);
		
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
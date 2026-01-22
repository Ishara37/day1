package fundamentals;

public class SomeMoreMethods {
	static int sumArrayElements(int[] arr) {
		int sum=0;
		for(int i=0;i<arr.length;i++) {
			sum=sum+arr[i];
			
			
		}
		return sum;
		
	}
		
	void printSquare(int num){
		System.out.println("the square is : "+num*num);
	}
	
	static int findLargest(int[]arr){
		int largest=arr[0];
		for(int i=1;i<arr.length;i++) {
			if(arr[i]>largest) {
				largest=arr[i];
			}
		}
		return largest;
		
	}

}

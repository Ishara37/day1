package fundamentals;

public class ArrayDemo3 {

	public static void main(String[] args) {
		int[] numbers= {10,20,30,40};
		System.out.println("Going to add all elements of array : ");
		int sum=0;
		 for(int i=0;i<=numbers.length-1;i++) {
			 sum=sum+numbers[i];
		//	 System.out.println(sum);
			 
		 }
		 System.out.println("Sum of all elements of array : "+sum);
	}

}

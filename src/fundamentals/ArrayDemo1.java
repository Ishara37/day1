package fundamentals;

public class ArrayDemo1 {
//way 1 for creating array and inserting value
	public static void main(String[] args) {
		
		String[] names = {"Ishara","Mukesh","Amit"};
		System.out.println("array length/size is : "+names.length);
		 
		int[] numArr1=new int[4];
		numArr1[0]=10;
		numArr1[1]=20;
		numArr1[2]=30;
		numArr1[3]=40;
		
		//Way 2 for creating array and inserting array
		int[] numArr2= {10,20,30,40};
		
		
		//Printing array Elements using for loop
		for(int i=0;i<=numArr2.length-1;i++) {
			System.out.println(numArr1[i]);
			System.out.println(numArr2[i]);
		}
		//print array Elements using for each loop
		System.out.println("Print using for Each loop");
		for(int num:numArr1) {
			System.out.println(num);
		}
		for(String name:names) {
			System.out.println(name);
		}

	}

}

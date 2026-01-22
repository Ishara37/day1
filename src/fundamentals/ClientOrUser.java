package fundamentals;

public class ClientOrUser {

	public static void main(String[] args) {
	 
		 //1. add all elements of array and print square of result
		
		int [] array= {10,20,30,40,50};
		
		//call sumArrayElements()
		
	int sumArr	=SomeMoreMethods.sumArrayElements(array);
	
	
	//calling printSquare method
	
	SomeMoreMethods obj=new SomeMoreMethods();
	obj.printSquare(sumArr);
	
	//call
//int largest	=SomeMoreMethods.findLargest(array);
System.out.println(SomeMoreMethods.findLargest(array));
	
		
		
	

	}

}

package exceptions;

public class ExceptionDemo8 {

	public static void main(String[] args) {
		int arr[]= {1,2,3,4,5,6};
		try {
		
		System.out.println(arr[10]);

	}
		catch(Exception ex) {
			System.out.println("You Entered at exception");
			
		}
	finally{
		System.out.println("You entered at finally");
	}
	}
		}



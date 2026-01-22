package exceptions;

import java.util.Scanner;

public class ExceptionDemo6 {

	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter the name ");
		String enteredName=scanner.next();
		try {
		if(enteredName.equals("subodh")) {
			
			Exception exception=new Exception("Subodh not allowed ");
			throw exception;
			
		}
		}
		catch(Exception e) {
			System.out.println(e.getMessage());
			return;
			
		}
		
		System.out.println("Welcome ===="+enteredName);

	}

}

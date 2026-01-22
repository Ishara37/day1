package exceptions;

import java.util.Scanner;

public class ExceptionDemo9 {

	public static void main(String[] args) {
	Scanner scanner=new Scanner(System.in) ;
	System.out.println("Enter a number : ");
	try {
	int num1=scanner.nextInt();
	System.out.println("Hi you entered number");
	

	}
	catch(Exception ex) {
		System.out.println("You entered String its Exception");
	}
	 
	}

}

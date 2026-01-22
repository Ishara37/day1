package exceptions;

import java.util.Scanner;

public class ExceptionDemo7 {

	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter a number1 ");
		int num1=scanner.nextInt();
		System.out.println("Enter a number2 ");
		int num2=scanner.nextInt();
		double div;
		try {
		 div=num1/num2;
		System.out.println("Division "+div);
		}
		
		catch(Exception ex) {
			System.out.println("Cannot divide by 0");
			
			
		}
		
		System.out.println("end of the program")
;
	}
	

}

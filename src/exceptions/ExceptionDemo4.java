package exceptions;

import java.util.Scanner;

public class ExceptionDemo4 {

	public static void main(String[] args) {
	//	100/0-> JVM is throwing exception
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter your name ");
		String name=scanner.nextLine();
		
		try {
			if(name.equals("isha")) {
				Exception exception=new Exception("you are not permited");
				
				throw exception;
			}
		}
		catch(Exception e) {
			System.out.println(e.getMessage());
			System.out.println("Hello I have executed in right entry case ");
		}
		System.out.println("Hello Name= "+name);
		System.out.println("main thanks end");
		

	}

}

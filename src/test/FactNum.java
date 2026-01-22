package test;

import java.util.Scanner;

public class FactNum {

	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		System.out.print("Enter any number : ");
		int num=scanner.nextInt();
		int fact=1;
		
		for(int i=1;i<=num;i++) {
			fact=i*fact;
			
			
		}
		System.out.println("The factorial of num is "+fact);
		 
		

	}


}

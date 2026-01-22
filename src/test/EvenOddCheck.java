package test;

import java.util.Scanner;

public class EvenOddCheck {
	public static void main(String[]args) {
		System.out.println("Enter a number ");
		Scanner scanner=new Scanner(System.in);
		int num=scanner.nextInt();
		Check(num);
	}
	
	public static void  Check(int num) {
		if(num%2==0 ) {
			System.out.println("It is even");
			
		}
		else {
			System.out.println("It is odd");
		}
		
	}}
	



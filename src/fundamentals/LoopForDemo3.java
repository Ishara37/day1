package fundamentals;

import java.util.Scanner;

//sum of numbers

public class LoopForDemo3 {

	public static void main(String[] args) {
		int sum=0;
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter any number : ");
		int number=scanner.nextInt();
		for(int i=0;i<=number;i++) {
			sum=sum+i;
			
		}
		System.out.println("The sum of " +number + "= " +sum );
		
		

	}

}

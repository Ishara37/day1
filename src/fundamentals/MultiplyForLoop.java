package fundamentals;

import java.util.Scanner;

public class MultiplyForLoop {

	public static void main(String[] args) {
		int mul=1;
		Scanner scanner=new Scanner (System.in);
		System.out.println("Enter any number for multiplication table : ");
		int num=scanner.nextInt();
		for(int i=1;i<=10;i++) {
			mul=num*i;
			System.out.println(num+"*"+i+"=" +mul);
			
		}
		
		 

	}

}

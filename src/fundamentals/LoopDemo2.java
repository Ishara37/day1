package fundamentals;

import java.util.Scanner;

//multiple of 2
public class LoopDemo2 {

	public static void main(String[] args) {
		//int mult;
		Scanner scanner=new Scanner (System.in);
		System.out.println("Enter any number you want :");
		int num=scanner.nextInt();
		for(int i=1;i<=10;i++) {
			//mult=num*i;
			System.out.println(+num +"*"+i+ "="+num*i);
			
		}
		 

	}

}

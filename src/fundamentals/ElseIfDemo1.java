package fundamentals;

import java.util.Scanner;

public class ElseIfDemo1 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter the valur of x: ");
		int x = scanner.nextInt();
		if (x == 10) {
			System.out.println("X is " + x);
		} else if (x == 30) {
			System.out.println("X is " + x);
		} else if (x == 20) {
			System.out.println("X is " + x);
		} else {
			System.out.println("no condition match");
		}

	}

}

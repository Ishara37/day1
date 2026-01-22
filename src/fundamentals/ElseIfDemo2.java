package fundamentals;

public class ElseIfDemo2 {

	public static void main(String[] args) {
		int age=50;
		if(age==10) {
			System.out.println("You are "+age +" years old");
		}
		else if(age==30) {
			System.out.println("You are "+age +" years old");
		}
		else if (age==50) {
			System.out.println("You are "+age +" years old");
		}
		else if (age==60) {
			System.out.println("You are "+age +" years old");
		}
		else {
			System.out.println("You didn't satisfy age condition!");
		}

	}

}

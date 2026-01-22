package fundamentals;

public class SwitchCaseDemo2 {

	public static void main(String[] args) {
		int x = 2;
		switch (x) {
		case 1:
			System.out.println("Good Morning");
			break;
		case 2:
			System.out.println("Good Morning Beautiful!");
			break;
		case 3:
			System.out.println("Happy Halloween!");
			break;
		default:
			System.out.println("condition not matched!");
			break;
		}
	}

}

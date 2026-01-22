package fundamentals;

public class OperatorDemo3 {
	public static void main(String[] args) {

		String season = "Summer";
		int temperatur = 10;
		// Logical OR|| Example

		if (season.equals("winter") || temperatur < 0) {
			System.out.println("Alert: It is cold.");

		} else {
			System.out.println("Alert: Temperature is mild");
		}

	}

}

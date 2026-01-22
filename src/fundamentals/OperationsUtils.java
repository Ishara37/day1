package fundamentals;
//method overloading==same method with different parameters(within same class)

public class OperationsUtils {


	static int sum(int num1, int num2) {

		int sum = num1 + num2;
		return sum;
	}

	void mul(int num1, int num2) {

		int mul = num1 * num2;
		System.out.println(mul);

	}

	static int mul(int num1, int num2, int num3) {

		int mul = num1 * num2 * num3;
		return mul;

	}

}

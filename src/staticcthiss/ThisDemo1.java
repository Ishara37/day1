package staticcthiss;

public class ThisDemo1 {
	int age=50;//instance variable
	
	void printAge() {
		int age=20;           //local variable must be initalize;
		System.out.println(age);
		System.out.println(this.age);
		System.out.println(this);
	}
	public static void main(String[]args) {
		//printAge();//error..static method can call static directly
		
		ThisDemo1 obj =new ThisDemo1();
		obj.printAge();
		
		
		
	}
	@Override
	public String toString() {
		return  ""+ age;
	}

}

package encapsulation;

public class Student {
	String name;
	private int age;
	private double gpa;
	
	Student(){
		
	}
	
	Student (String name, int age, double gpa){
		this.name=name;
		this.age=age;
		this.gpa=gpa;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
 
		if(age>1) {
			

			this.age = age;
		}
		else {
			System.out.println("Enter a valid age ");
		}
	}
	

	public double getGpa() {
		return gpa;
	}

	public void setGpa(double gpa) {
		this.gpa = gpa;
	}

}

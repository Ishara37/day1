package classobject;
//Assignment 1

public class Student {
	String name;
	int rollno;
	 
	char grade;
	
	Student(){ //default constructor
		
	}

   Student(String name, int rollno,char grade) { //parameter constructor
	this.name=name;
	this.rollno= rollno;
	 
	this.grade=grade;
	
}

	 @Override
	 public String toString() {
		return "Student [name=" + name + ", rollno=" + rollno + ", grade=" + grade + "]";
	 }
}

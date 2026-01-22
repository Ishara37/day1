package staticcthiss;
//value of final variable cannot be modified

public class Student {
	int sid;
	String sname;
	//static variable or method is property of class(not any particular object)
//final static String sUniversity ="nepalUniversity";
	static String sUniversity ="nepalUniversity";
	
	public static void main(String[] args) {
		Student student = new Student();
		
		System.out.println(student.sid+ " "+student.sname+" "+student.sUniversity);
		Student student1 = new Student();
		
		System.out.println(student1.sid+ " "+student1.sname+" "+student1.sUniversity);
		
		//student1.sUniversity="oxford";
		
		System.out.println(student1.sid+ " "+student1.sname+" "+student1.sUniversity);
		
		
		
		Student.sUniversity="oxford";
		System.out.println(student1.sid+ " "+student1.sname+" "+student1.sUniversity);
		System.out.println(student.sid+ " "+student.sname+" "+student.sUniversity);
		
	}
	

}

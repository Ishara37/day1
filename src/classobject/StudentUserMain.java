package classobject;

public class StudentUserMain {

	public static void main(String[] args) {
		Student student=new Student();
		System.out.println(student.name +" " +student.rollno+" "+student.grade );
		
		
		Student student1=new Student("Ishara",12,'A');  
	 
		System.out.println(student1.name +" " +student1.rollno+" "+student1.grade );
		 
		
		Student student2=new Student("Amit",12,'B');
		 
		System.out.println(student2.name +" " +student2.rollno+" "+student2.grade );
	 
		
		
		Student student3= new Student("Brandon",15,'C');
		System.out.println(student3.name +" " +student3.rollno+" "+student3.grade );
		System.out.println(student3);
	 
		
		
		 
		
		
		 
		
		 

	}

}

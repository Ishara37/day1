package encapsulation;

public class MainStudent {

	public static void main(String[] args) {
		Student student = new Student("Ishara",28,4.99);
		 String name1=student.name;
		 System.out.println(name1);
		
		
		student.setName("Amit");
		System.out.println(student.getName());
		
		student.setAge(-30);
		student.setAge(30);
		
		System.out.println(student.getAge());

	}

}

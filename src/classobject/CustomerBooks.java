package classobject;

public class CustomerBooks {

	public static void main(String[] args) {
		Books obj =new Books();
		System.out.println("Title : "+obj.title +" Author: "+obj.author +" Price: " +obj.price);
		 
	
	Books obj2=new Books ("Java Basics","Sweta");
	
	System.out.println("Title : "+obj2.title +" Author: "+obj2.author +" Price: " +obj2.price);
	

	Books obj1= new Books("Python Pro","Alex",349.5);//parameterized constructor 
	System.out.println("Title : "+obj1.title +" Author: "+obj1.author +" Price: " +obj1.price);
	

}
}

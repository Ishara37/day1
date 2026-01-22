package classobject;

public class User1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Dog dog1=new Dog();//here dog1 is a reference variable
		Dog dog2=new Dog();
		
		//constructor is the special type of method which Dog()
		
		System.out.println(dog1.name);
		System.out.println(dog1.price);
		System.out.println(dog1.color);
		System.out.println(dog1.breed);
		
		System.out.println(dog2.name);
		//i want to modify name of dog 1
		dog1.name="Tommy";
		System.out.println(dog1.name);
		//dog1 is going to bark
		dog1.bark();
		dog2.jump();
		 


	}

}

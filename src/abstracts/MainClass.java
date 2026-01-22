package abstracts;

public class MainClass {

	public static void main(String[] args) {
	//	Dog dog1=new Dog();//no object for abstract error
		
		Dog dog1 =new LazyPetDog();
		dog1.bark();
		dog1.jump();
		dog1=new StreetDog();
		dog1.jump();
		
	

	}

}

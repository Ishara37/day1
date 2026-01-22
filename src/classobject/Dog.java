package classobject;

public class Dog {
		//attributes//instance variable//fields
		//instance and object both are same
	
		String name="Jaccky";
		String color="Brown";
		int price=1100;//default 0
		String breed;
		
	void bark() {
		System.out.println("Dog is barking");
	}
	void jump() {
		System.out.println("Dog is jumping");
	}
	Dog(){//default (no-arg) constructor, no return type,same name as class;//it is provided by java if we do not write it here(provided there is no other constructor
		
	}

}

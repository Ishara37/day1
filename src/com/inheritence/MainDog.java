package com.inheritence;

public class MainDog {

	public static void main(String[] args) {
	 
		ChildDog dd=new ChildDog();
		dd.run();
	    dd.bark();
		dd.walk();
		
		ChildDog dd2=new ChildDog();
		dd2.run();
	    dd2.bark();
		dd2.walk();
		
		Dog dd1=new Dog();
		dd1.run();
		//dd1.bark();
		dd1.walk();
		
		//parent reference variable can control children
		dd1=new ChildDog();
		dd1.run();
		dd1.walk();
	//	dd1.bark();
		((ChildDog)dd1).bark();//downcasting needed or calling specific method of child
		
		
	}

}

package com.inheritence;

public class MainAnimal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Animal animal=new Animal();
		animal.eat();
		animal.sleep();
		
		
		System.out.println("**********************");
		
		
		
		ChildCow cow=new ChildCow();
		cow.eat();
		cow.sleep();
		cow.run();
		
		System.out.println("**********************");
		
		animal=new ChildCow();
		animal.eat();
		animal.sleep();
		((ChildCow) animal).run();//downcasting

	}

}

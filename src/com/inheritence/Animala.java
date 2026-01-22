package com.inheritence;

//one name many forms polymorphism it occurs in many classes that are related to each other by inheritance
public class Animala {

	void jump() {
		System.out.println("Jumping 3 meters");
	}

	public static void main(String[] args) {
		Animala animal = new Animala();
		animal.jump();
		animal = new Lion();
		animal.jump();
		animal = new Dog2();
		animal.jump();
	}

}

class Lion extends Animala {
	@Override
	void jump() {
		System.out.println("Lion jumping 5 meters");
	}
}

class Dog2 extends Animala {
	@Override
	void jump() {
		System.out.println("Dog jumping 4 meters");
	}
}
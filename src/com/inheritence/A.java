package com.inheritence;

public class A {
	String name ="Isha";
	String color ="Purple";
	
	 void show() {
		System.out.println("name is "+name);
		System.out.println("Color is "+color);
	}


  static class B extends A{
	String name = "Aman";
	@Override
	public void show() {
		System.out.println("Name "+name);
		System.out.println("this.name "+this.name);
		System.out.println("Super.name"+super.name);
		System.out.println("color "+color);
		System.out.println("this.color "+this.color);
		System.out.println("Super.name"+super.name);
		System.out.println("color "+color);
		System.out.println("Super.color"+super.color);
		System.out.println("*****************");
		super.show();
	}


  static class Cmain{
	 
	public static void main(String[] args) {
		B b =new B();
		b.show();
	}
}
  }
}
  







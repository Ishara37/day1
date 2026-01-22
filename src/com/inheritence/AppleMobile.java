package com.inheritence;
//inheritance represent IS-A relationship
//parent class is also known as super class /base class
//child class is also known as sub class or derived class
//method overriding always require inheritence relationship
//modifying existing method of parent class for child class
//static method are not inherited
public class AppleMobile extends Mobile{
	@Override
	void ring() {//overridden method
		System.out.println("Child is ringing method overriding");
	}

	void dance() {//specific char 
		System.out.println("dancing ....appleMobile");
	}
	

}

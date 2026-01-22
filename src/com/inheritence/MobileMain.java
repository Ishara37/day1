package com.inheritence;

public class MobileMain {

	public static void main(String[] args) {
		Mobile mobile=new Mobile();
		mobile.ring();
		//mobile.dance(); 
		
		AppleMobile appleMobile =new AppleMobile();
		appleMobile.ring();
		appleMobile.dance();

	}

}

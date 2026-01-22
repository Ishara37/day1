package com.inheritence;

public class Circle extends Shape{
	double radius;
	
	Circle (double radius){
		this.radius=radius;
	}
	@Override
	void area(  ){
		double area=Math.PI*radius*radius;
		System.out.println("The area of Circle %.2f "+area);
		
		
	}

}

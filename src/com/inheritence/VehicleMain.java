package com.inheritence;

public class VehicleMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Vehicle vehicle=new Vehicle();
		vehicle.horn();
		
		Car car=new Car();
		car.horn();
		car.play();
		
		Bike bike=new Bike();
		bike.horn();
		bike.display();

	}

}

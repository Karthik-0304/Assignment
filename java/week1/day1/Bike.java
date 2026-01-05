package week1.day1;

import week1.day1.*;
public class Bike {
	public void applybreak() {
		System.out.println("Bike's Applied break");
	}
	public void soundHorn() {
		System.out.println("Bike's Sound horn");
	}
	public static void main(String[] args) {
		Car car= new Car();
		car.applybreak();
		car.soundHorn();
		
		Bike bike=new Bike();
		bike.applybreak();
		bike.soundHorn();
	}

}

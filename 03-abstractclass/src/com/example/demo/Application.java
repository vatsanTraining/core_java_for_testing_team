package com.example.demo;

public class Application {

	
	public static void printPremium(Insurance obj) {
		
		System.out.println(obj.calculatePremium());
		
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		Insurance motor = new MotorInsurance(2300, "Ramesh", 500000, "Bike");
		
		 // double premium=obj.calculatePremium();
		  
		  
		  //System.out.println(premium);
		
		Insurance life = new LifeInsurance(4500, "Suresh", 100000, 25);
		
		
		printPremium(life);
		printPremium(motor);
		
		
	}

}

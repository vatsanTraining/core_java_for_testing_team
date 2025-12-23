package com.example.demo;

public class LifeInsurance extends Insurance {

	
	private int age;
	
	
	
	
	public LifeInsurance(int policyNumber, String policyHolderName, double policyAmount, int age) {
		super(policyNumber, policyHolderName, policyAmount);
		this.age = age;
	}




	@Override
	public double calculatePremium() {
		
		
//		if(age<40) {
//			return 2000.00;
//		}else {
//			return 1000.00;
//		}
		
		
		System.out.println("==== Inside LIFE");


		return age>40?2000.00:1000.00;
	}

}

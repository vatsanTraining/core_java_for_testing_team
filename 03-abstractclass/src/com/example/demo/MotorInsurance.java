package com.example.demo;

public class MotorInsurance extends Insurance {

	
	private String type;
	
	
	
	public MotorInsurance(int policyNumber, String policyHolderName, double policyAmount, String type) {
		super(policyNumber, policyHolderName, policyAmount);
		this.type = type;
	}



	@Override
	public double calculatePremium() {
		
		System.out.println("==== Inside Motor");
		switch (this.type.toLowerCase()) {
		case "car":
			return 1000;
		case "bike":
			return 500;
		default:
			return 100;
		}
		
	}

}

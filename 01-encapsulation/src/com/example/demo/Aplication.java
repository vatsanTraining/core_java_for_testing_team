package com.example.demo;

public class Aplication {

	public static void main(String[] args) {

		CreditCard amex = new CreditCard();

		System.out.println(amex.toString());
		
		CreditCard visa = new CreditCard();
		
		visa.setCardNumber(102030);
		visa.setCardHolderName("Suresh");
		visa.setCreditLimit(-2000);
		
		System.out.println(visa.toString());
		
		
		CreditCard master = new CreditCard(102303,"Ramesh",700000);
		
		System.out.println(master.toString());
	}

}

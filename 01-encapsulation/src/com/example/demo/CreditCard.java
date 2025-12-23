package com.example.demo;

public class CreditCard {

	private long cardNumber;
	private String cardHolderName;
	private double creditLimit;
	
	
	public CreditCard() {
		this(100,"guest",100000);
	}


	public CreditCard(long cardNumber, String cardHolderName, double creditLimit) {
		super();
		this.cardNumber = cardNumber;
		this.cardHolderName = cardHolderName;
		this.creditLimit = creditLimit;
	}
	
	public long getCardNumber() {
		return cardNumber;
	}


	public void setCardNumber(long cardNumber) {
		this.cardNumber = cardNumber;
	}


	public String getCardHolderName() {
		return cardHolderName;
	}


	public void setCardHolderName(String cardHolderName) {
		this.cardHolderName = cardHolderName;
	}


	public double getCreditLimit() {
		return creditLimit;
	}


	public void setCreditLimit(double creditLimit) {
		
		if(creditLimit>0) {
		  this.creditLimit = creditLimit;
		}
	}


	public String toString() {
		
		return this.cardHolderName + this.creditLimit;
	}
}

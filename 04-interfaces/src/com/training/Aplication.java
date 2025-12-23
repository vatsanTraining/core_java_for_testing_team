package com.training;

import com.training.ifacees.Function;

public class Aplication {

	public static void print(Function poly,double arg) {
		
		System.out.println(poly.apply(arg));
		
	}
	
	public static void main(String[] args) {

		
		try {
			print(new InrToUsd(),Double.parseDouble(args[0]));
		} catch (NumberFormatException e) {
			// TODO Auto-generated catch block
			//e.printStackTrace();
			
			System.err.println("ERR-101 Argument Should be Double and Not String-Eg:100.00");
		}
		
		
		print(new InrToDhiram(),100);
		
	//	print(new String("abc"),50); 
		//cannot pass String becoz its not implementing Function Interface
		
		
	}

}

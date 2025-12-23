package com.example.demo;

import java.time.LocalDate;
import java.time.Month;
import java.util.Iterator;

import com.example.demo.services.PlayerService;

public class Application {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		Player dravid = new Player(1010, "Dravid", (short)27, LocalDate.of(1989, Month.OCTOBER, 12));

		Player dravid1 = new Player(1010, "Dravid", (short)27, LocalDate.of(1989, Month.OCTOBER, 12));

		PlayerService service = new PlayerService();
		
		 String response=service.showPlayer(dravid);
		 
		 System.out.println(response);
		 
	String result= service.showPlayer("Dhoni");
		 
		 System.out.println(result);
		 
		 // Line No 18,22 we call instance method using object reference
		 // Line 31 we static method by using Class Name
		 // STATIC METHOD => CLASSNAME.METHODNAME()
		 // INSTANCE METHOD => OBJECTREFERNCE.METHODNAME();
		 
		   System.out.println( PlayerService.getJerserNumber(dravid));
		      
		   System.out.println(dravid.toString());
		   
		   System.out.println("is Equal=>"+dravid.equals(dravid1));
		   
		   CricketPlayer sundar = new CricketPlayer(203030,
				   "Washington sundar", (short)45, 
				      LocalDate.of(1997,10,10), 500, 10);
		   
		   System.out.println(sundar);
		   
		   
		   
			Player samrat = new Player(2010, "Virat", (short)37, LocalDate.of(1989, Month.OCTOBER, 12));

			Player ninedulkar = new Player(3010, "Ninedulkar", (short)47, LocalDate.of(1989, Month.OCTOBER, 12));

			Player  binny= new Player(4010, "Binny", (short)57, LocalDate.of(1987, Month.OCTOBER, 12));

			Player  kenny= new Player(5010, "kenny", (short)67, LocalDate.of(1987, Month.OCTOBER, 12));

			Player  srinath= new Player(5010, "Srinath", (short)87, LocalDate.of(1987, Month.OCTOBER, 12));

		System.out.println("is Added :="+ service.addPlayer(binny));
		
		System.out.println("is Added :="+ service.addPlayer(ninedulkar));
		
		System.out.println("is Added :="+ service.addPlayer(samrat));

		System.out.println("is Added :="+ service.addPlayer(kenny));

		System.out.println("is Added :="+ service.addPlayer(srinath));

		
		System.out.println("is Added :="+ service.addPlayer(srinath));

		Player[] players=service.getPlayers();
		           
		           
		           for(Player eachPlayer : players) {
		        	   
		        	   if(eachPlayer!=null) {
		        		   System.out.println(eachPlayer);
		        	   }
		           }
		           
		
		
		
		   
	}

}

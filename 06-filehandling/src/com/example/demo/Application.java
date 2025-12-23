package com.example.demo;

import java.io.IOException;
import java.time.LocalDate;
import java.time.Month;
import java.util.List;

import com.example.demo.services.TextFileService;

public class Application {

	public static void main(String[] args) {
		
		TextFileService service = new TextFileService();
		
		Player dravid=new Player(1027, "Srikanth", (short)26, LocalDate.of(1987, Month.OCTOBER, 12));

		
		System.out.println("is Added"+ service.writeToFile(dravid));
		
		
		try {
			List<Player> players =service.readFromFile();
			
			for(Player eachPlayer:players) {
				System.out.println(eachPlayer);
			}
		} catch (IOException e) {
			e.printStackTrace();
		}

	}

}

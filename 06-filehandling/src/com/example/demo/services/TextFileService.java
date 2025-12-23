package com.example.demo.services;

import com.example.demo.Player;
import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class TextFileService {

	
	public boolean writeToFile(Player player) {
		
		boolean result = false;
		
		PrintWriter writer=null;
		
		try {
			 writer = new PrintWriter(new FileWriter(new File("player.txt"),true));

			writer.println(player);
			
			result =true;
		
		} catch (IOException e) {
			e.printStackTrace();
		}finally {
			
			writer.close();
		}
		
		
		
		
		return result;
		
	}
	
	
	public List<Player> readFromFile() throws IOException {
		
		
		List<Player> list = new ArrayList<>();
		
		BufferedReader reader = 
				new BufferedReader(new FileReader(new File("player.txt")));
		
		
		String line =null;
		
		while((line=reader.readLine())!=null) {
			
			String[] values = line.split(",");

			Player player = new Player();

			player.setPlayerName(values[0]);
			player.setJerseyNumber(Short.parseShort(values[1]));
			player.setDateOfBirth(LocalDate.parse(values[2]));
		
			list.add(player);
		}
		
		reader.close();
		
		return list;
		
	}
}

package com.example.demo.services;

import com.example.demo.Player;

public class PlayerService {

	
	private Player[] players;
	
	private static int idxPos ;
	
	
	
	public PlayerService() {
		super();
		
		this.players = new Player[5];
		
	}

	public boolean addPlayer(Player player) {
		
		boolean isAdded = false;
		if(idxPos<=4) {
		this.players[idxPos]=player;
		
		isAdded = true;
		idxPos++;
		
		}
		return isAdded;
	}
	
	public String showPlayer(Player player) {
		
		return player.getPlayerName();
	}
	
	//overloaded method, the argument get changed from Player to String
	// note the method name is same
	
	public String showPlayer(String  playerName) {
		
		return playerName.toUpperCase();
	}
	
	
	public static short getJerserNumber(Player player) {
		
		return player.getJerseyNumber();
	}
	
	public Player[] getPlayers() {
		
		return this.players;
	}
	
}

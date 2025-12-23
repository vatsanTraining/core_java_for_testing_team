package com.example.demo;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.Objects;


public class Player implements Comparable<Player> {

	private int playerNumber;
	private String playerName;
	private short jerseyNumber;
	private LocalDate dateOfBirth;
	
	public Player() {
		super();
	}
	public Player(int playerNumber, String playerName, short jerseyNumber, LocalDate dateOfBirth) {
		super();
		this.playerNumber = playerNumber;
		this.playerName = playerName;
		this.jerseyNumber = jerseyNumber;
		this.dateOfBirth = dateOfBirth;
	}
	public int getPlayerNumber() {
		return playerNumber;
	}
	public void setPlayerNumber(int playerNumber) {
		this.playerNumber = playerNumber;
	}
	public String getPlayerName() {
		return playerName;
	}
	public void setPlayerName(String playerName) {
		this.playerName = playerName;
	}
	public short getJerseyNumber() {
		return jerseyNumber;
	}
	public void setJerseyNumber(short jerseyNumber) {
		this.jerseyNumber = jerseyNumber;
	}
	public LocalDate getDateOfBirth() {
		return dateOfBirth;
	}
	public void setDateOfBirth(LocalDate dateOfBirth) {
		this.dateOfBirth = dateOfBirth;
	}
	
	
	@Override
	public int hashCode() {
		return Objects.hash(dateOfBirth, jerseyNumber, playerName, playerNumber);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Player other = (Player) obj;
		return Objects.equals(dateOfBirth, other.dateOfBirth) && jerseyNumber == other.jerseyNumber
				&& Objects.equals(playerName, other.playerName) && playerNumber == other.playerNumber;
	}
	@Override
	public String toString() {

		return this.playerName +"," +this.jerseyNumber +","+this.dateOfBirth;
	}
	@Override
	public int compareTo(Player o) {

		//return this.playerName.compareTo(o.playerName);
		
	
//		if(this.jerseyNumber >o.getJerseyNumber()) return 1;
//		if(this.jerseyNumber <o.getJerseyNumber()) return -1;
//		return 0;
//		
		
		Comparator<Player> comp =  Comparator.comparingInt(Player::getPlayerNumber);
	
		return Objects.compare(this, o, comp);
	
	}
	
	
	
}

package com.example.demo;

import java.time.LocalDate;

public class CricketPlayer extends Player {

	
	private int runsScored;
	private int wicketsTaken;
	
	public CricketPlayer() {
		super();
	}

	
	public CricketPlayer(int playerNumber, String playerName, short jerseyNumber, LocalDate dateOfBirth, int runsScored,
			int wicketsTaken) {
		super(playerNumber, playerName, jerseyNumber, dateOfBirth);

		this.runsScored = runsScored;
		this.wicketsTaken = wicketsTaken;
	}


	public int getRunsScored() {
		return runsScored;
	}


	public void setRunsScored(int runsScored) {
		this.runsScored = runsScored;
	}


	public int getWicketsTaken() {
		return wicketsTaken;
	}


	public void setWicketsTaken(int wicketsTaken) {
		this.wicketsTaken = wicketsTaken;
	}


	@Override
	public String toString() {
		return "CricketPlayer [runsScored=" + runsScored + ", wicketsTaken=" + wicketsTaken + ","
				+ super.toString() + "]";
	}


	
	
}

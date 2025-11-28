package com.mg.Lab12;

import java.util.HashSet;
import java.util.Iterator;

public class Account {
	
	private int balance;
	private String accNo;
	
	//Initiate an object of HashSet
	HashSet<Integer> hs = new HashSet<>();
	
	// Constructor
	public Account(String acc, int bal) {
		this.balance = bal;
		this.accNo = acc;
	}
	
	// Deposit into account
	public void deposit(int amount) {
		this.balance += amount;
		hs.add(amount);
	}
	
	// Withdraw from the account
	public void withdraw(int amount) {
		this.balance -= amount;
		if(balance > 0) {
			hs.add(-amount);
		}
	}
	
	// Add value to HashSet
	public void addBalanceToSet() {
		hs.add(balance);
	}
	
	// Display the remaining Balance
	public double remainingBalance(){

		double count = 0;
		Iterator<Integer> it = hs.iterator();

		// Loop through all the HashSet values
		// and Add the total to 'count'
		while(it.hasNext()) {
			count = count + it.next();
		}

		return count;
	}
	
	// HashSet size
	public Integer hashSetSize() {
		return hs.size();		
	}
}

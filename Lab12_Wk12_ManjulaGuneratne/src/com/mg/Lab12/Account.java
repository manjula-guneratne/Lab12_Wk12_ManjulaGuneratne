package com.mg.Lab12;

import java.util.HashSet;
import java.util.Iterator;

public class Account {
	
	private int balance;
	private String accNo;
	
	//Initiate an object of HashSet
	HashSet<Integer> hs = new HashSet<>();
	
	public Account(String acc, int bal) {
		this.balance = bal;
		this.accNo = acc;
	}
	
	public void deposit(int amount) {
		this.balance += amount;
		hs.add(amount);
	}
	
	public void withdraw(int amount) {
		this.balance -= amount;
		hs.add(-amount);
	}
	
	public void addBalanceToSet() {
		hs.add(balance);
	}
	
	public double remainingBalance(){

		double count = 0;
		Iterator<Integer> it = hs.iterator();

		while(it.hasNext()) {
			count = count + it.next();
		}

		return count;
	}
	
	public Integer hashSetSize() {
		return hs.size();		
	}
}

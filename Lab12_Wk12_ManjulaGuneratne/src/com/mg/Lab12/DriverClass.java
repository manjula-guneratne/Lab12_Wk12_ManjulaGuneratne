package com.mg.Lab12;

import java.util.Scanner;

public class DriverClass {
	
	public static void main(String[] args) {
		Account acc1 = new Account("123ABC",1000);
		acc1.addBalanceToSet();
		
		Scanner scan = new Scanner(System.in);
		
		char choice = 'd';
		int input_value;
		
		System.out.println("This is your starting balance: "+acc1.remainingBalance()+"\n");
		
		while(choice !='e') {
			// Input user chooses
			System.out.println("Do you want to Deposit(d), Withdraw(w) or exit(e)");
			choice = scan.next().charAt(0);			

			switch(choice) {
			case 'd':
				System.out.print("Enter the amount Deposited: ");
				input_value = scan.nextInt();
				acc1.deposit(input_value);
				break;
			case 'w':
				System.out.print("Enter the amount Withdrawed: ");
				input_value = scan.nextInt();
				acc1.withdraw(input_value);
				break;
			case 'e':
				System.out.print("Number of transaction: "+acc1.hashSetSize()+"\n");
				System.out.println("Account1 balance: "+acc1.remainingBalance());
				break;
			}
		}
		
		
	}
}

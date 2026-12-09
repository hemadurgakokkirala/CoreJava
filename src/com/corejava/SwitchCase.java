package com.corejava;

import java.util.Scanner;

public class SwitchCase {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a;
		double price;
		int ch;
		int age;
		double discount;
		Scanner sc = new Scanner(System.in);
		System.out.println("Select Ticket Type:");
		System.out.println("1. Silver - Rs.200\r\n"
				+ "2. Gold - Rs.300\r\n"
				+ "3. Platinum - Rs.500\r\n"
				+ "4. Exit\r\n");
		
		do {
		System.out.println("Enter your choice : ");
		ch = sc.nextInt();
		System.out.println("Enter your age : ");
		age = sc.nextInt();
		
			switch(ch) {
			case 1 : price = 200;
					 if(age >= 60) {
						 discount = 200 * 10/100;
						 price = 200 - discount;
						 System.out.println("Silver Ticket Price : "+price);
						 break;
					 }else {
						 System.out.println("Silver Ticket Price : "+price);
					 }
					 break;
			case 2 : price = 300;
					 if(age >= 60) {
						 discount = 300 * 10/100;
						 price = 300 - discount;
						 System.out.println("Gold Ticket Price : "+price);
					 }else {
						 System.out.println("GOld Ticket Price : "+price);
					 }
					 break;
			case 3 : price = 500;
			 		 if(age >= 60) {
			 			 discount = 500 * 10/100;
			 			 price = 500 - discount;
			 			 System.out.println("Platinum Ticket Price : "+price);
			         }else {
			        	 System.out.println("Platinum Ticket Price : "+price);
			         }
			         break;
			case 4 : System.out.println("Thank you!Visit Again");
					 break;
			default : System.out.println("Invalid Choice");
			}
		}while(ch!=4);

	}

}

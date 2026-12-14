package com.corejava;

import java.util.Scanner;

public class Arrays1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] numbers = new int[5];
		int[] num = new int[5];
		
		numbers[0] = 10;
		numbers[1] = 20;
		
		System.out.println(numbers[0]);
		
		for(int i=0; i<numbers.length; i++) {
			System.out.print(numbers[i]+" ");
		} 
		
		System.out.println();
		Scanner sc = new Scanner(System.in);
		
		for(int j = 0; j < num.length; j++) {
			System.out.println("Enter number at index " + j + " : ");
			num[j] = sc.nextInt();
		}
		
		for(int m = 0; m < num.length; m++) {
			System.out.print(num[m]+" ");
		}
		
		sc.close();

	}

}

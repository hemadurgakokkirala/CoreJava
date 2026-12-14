package com.corejava;

import java.util.Scanner;

public class ArraysAverage {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] num = new int[5];
		int sum = 0;
		int average =  0 ;
		Scanner sc = new Scanner(System.in);
		
		for(int i = 0; i < num.length; i++) {
			System.out.println("Enter a number "+i+" : ");
			num[i] = sc.nextInt();
		}
		
		for(int i = 0; i < num.length; i++) {
			System.out.print(num[i] + " ");
		}
		
		for(int i = 0; i < num.length; i++) {
			sum += num[i];
			average = sum/num.length;
		}
		
		System.out.println();
		System.out.println(average);
		
		sc.close();

	}

}

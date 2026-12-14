package com.corejava;

import java.util.Scanner;

public class Arrays2EvenOdd {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] num = new int[5];
		int even = 0;
		int odd = 0;
		Scanner sc = new Scanner(System.in);
		for(int i = 0; i < num.length; i++) {
			System.out.println("Enter a number at "+i+" : ");
			num[i] = sc.nextInt();
		}
		
		for(int i= 0; i < num.length; i++) {
			System.out.println(num[i]+" ");
		}
		
		for(int i = 0; i < num.length; i++) {
			if(num[i] % 2 == 0) {
				even += 1;
			}else {
				odd += 1;
			}
		}
		
		System.out.println("Even Count : "+even);
		System.out.println("Odd Count : "+odd);
		
		sc.close();

	}

}

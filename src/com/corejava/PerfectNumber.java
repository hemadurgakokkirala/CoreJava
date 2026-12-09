package com.corejava;

import java.util.Scanner;

public class PerfectNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int result=0;
		int result1=0;
		int x;
		int x1;
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Number : ");
		int num = sc.nextInt();
		
		System.out.print("Divisors are : ");
		for(int i=2; i<=num; i++) {
			if((num%i)==0) {
				x = num/i;
				System.out.print(x + " ");
				result += x;
			}
		}
		
		System.out.println();
		if(num==result) {
			System.out.println(num + " is a Perfect Number");
		}else {
			System.out.println(num + " is not a Perfect Number");
		}
		
		
		System.out.println("\nPerfect Numbers between 1 to 100 : ");
		for(int j=1;j<=100;j++) {
			result1 = 0;
			for(int a=1; a<j; a++) {
				if((j%a)==0) {
//					x1 = j/a;
					result1 += a;
				}
			}
			if(j==result1) {
				System.out.print(result1 + " ");
			}
		}
		
		sc.close();

	}

}

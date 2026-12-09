package com.corejava;

import java.util.Scanner;

public class NeonNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		int index;
		int result=0;
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Number : ");
		int num = sc.nextInt();
		
		int sqOfNum = num * num;
		System.out.println("Square of number : " + num + " * " + num + " = " +sqOfNum);
		String sod = String.valueOf(sqOfNum);
		
		for(int i = 0;i<sod.length();i++) {
//			index = Integer.parseInt(String.valueOf(sod.charAt(i)));
//			result += index;
			result += Integer.parseInt(String.valueOf(sod.charAt(i)));
		}
		
		System.out.println("Sum of Digits of " + sod + " is " + result);
		if(num==result) {
			System.out.println(num + " is a Neon Number");
		}else {
			System.out.println(num + " is not a Neon Number");
		}
		
		sc.close();
	}

}

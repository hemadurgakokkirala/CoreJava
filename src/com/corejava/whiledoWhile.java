package com.corejava;

import java.util.Scanner;

public class whiledoWhile {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int i=0;
		
		int x=0;		
		while(x<10) {
			x++;
			System.out.print(x+" ");
		}
		
		System.out.println();
		
		int y=10;
		while(y>0) {
			y--;
			System.out.print(y+" ");
		}
		
		System.out.println();
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number : ");
		int num = sc.nextInt();
		while(i<10) {
			i = i + 1;
			System.out.println(num + "*" + i + "=" + (num*i));
		}
		
		System.out.println();
		
		

	}

}

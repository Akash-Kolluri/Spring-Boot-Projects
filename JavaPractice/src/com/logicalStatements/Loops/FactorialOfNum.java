package com.logicalStatements.Loops;

import java.util.Scanner;

public class FactorialOfNum {

	public static void main(String[] args) {
		System.out.println("enter a number to give the factorial");
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int fact=1;
		if(n==0 || n==1) {
			fact=1;
		}
		else {
		for(int i=2;i<=n;i++) {
			fact*=i;
		}
		}
		System.out.println("The factorial of the number is : "+fact);
	}
	
}

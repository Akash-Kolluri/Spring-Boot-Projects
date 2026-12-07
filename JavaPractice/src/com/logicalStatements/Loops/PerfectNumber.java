package com.logicalStatements.Loops;

import java.util.Scanner;

public class PerfectNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("enter a number");
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int s=0;
		for(int i=1;i<=Math.sqrt(n);i++) {
			if (n%i==0) {
				s+=i;
				if (n/i!=n) {
					s+=n/i;
					
				}
			}
		}
		System.out.println(s==n);

	}

}

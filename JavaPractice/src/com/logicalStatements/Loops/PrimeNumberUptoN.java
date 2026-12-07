package com.logicalStatements.Loops;

import java.util.Scanner;

public class PrimeNumberUptoN {
   
	public static void main(String[] args) {
		System.out.println("enter a number to print prime upto that number :");
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		System.out.println("the prime NUmber are : ");
		for(int i=2;i<=n;i++) {
			int c=0;
			for(int j=1;j<=Math.sqrt(i);j++) {
				if (i%j==0) {
					if (j==i/j) {
					c+=1;
				}
					else{
						c+=2;}
					}
			
			}
			if (c==2) {
				System.out.println(i+" ");
			}
		}

	}

}

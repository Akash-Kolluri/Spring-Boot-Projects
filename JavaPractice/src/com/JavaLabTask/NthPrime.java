package com.JavaLabTask;

import java.util.Scanner;

public class NthPrime {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a number to find nth prime");
		int n=sc.nextInt();
		int c=0;
		
		int num=2;
		while(c<n) {
			int Dcnt=0;
			for(int i=2;i<=num/2;i++) {
				if(num%i==0) {
					Dcnt+=1;
				}
			}
			if(Dcnt==0) {
			
			c++;
			}
           num++;
		}
System.out.println(num-1);
	}

}

package com.JavaLabTask;

import java.util.Scanner;

public class NeonNum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int r=0;
		int s=0;
		int nSq=n*n;
		
		while (nSq>0) {
			r=nSq%10;
			
			s+=r;
			
			nSq=nSq/10;
		}
		
		if (s==n) {
			System.out.println("Given number is a Neon Number");
		}
		else {
			System.out.println("Not a neon Number");
		}

	}

}

package com.JavaLabTask;

import java.util.Scanner;

public class Prime {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a number");
		int n=sc.nextInt();
		int cnt=0;
		for (int i =2;i<n/2;i++) {
			if (n%i==0) {
				cnt+=1;
			}
		}
   if(cnt==0) {
	   System.out.println("The number is Prime ");
   }
   else {
	   System.out.println("Not a prime Number");
   }
	}

}

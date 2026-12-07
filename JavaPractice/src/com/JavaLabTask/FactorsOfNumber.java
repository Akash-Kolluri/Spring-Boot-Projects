package com.JavaLabTask;

import java.util.Scanner;

public class FactorsOfNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Factors of a number");
        System.out.println("enter a number");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        for(int i=1;i<=Math.sqrt(n);i++) {
        	if (n%i==0) {
        		System.out.println(i);
        		System.out.println(n/i);
        	}
        }
	}

}

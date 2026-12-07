package com.JavaLabTask;

import java.util.Scanner;

public class SumOfNumber {

	public static void main(String[] args) {
		System.out.println("Sum of numbers from 1 to n");
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int getSum=0;
		getSum=(n*(n+1))/2;
		System.out.println("The Sum is : "+getSum);

	}

}

package com.JavaLabTask;

import java.util.Scanner;

public class MultiplicationTables {

	public static void main(String[] args) {
		System.out.println("Enter your number to get multiplication table");
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		for(int i=1;i<=10;i++) {
			System.out.println(n+"*"+i+"="+n*i);
		}

	}

}

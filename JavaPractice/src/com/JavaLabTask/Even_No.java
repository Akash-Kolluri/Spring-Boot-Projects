package com.JavaLabTask;

import java.util.Scanner;

public class Even_No {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("enter the start and end numbers to print even numbers between them");
		Scanner sc=new Scanner(System.in);
		int st=sc.nextInt();
		int end=sc.nextInt();
		System.out.println("the even Numbers are :");
		for(int i=st;i<=end;i+=1) {
			if (i%2==0) {
				System.out.println(i);
			}
		}
		

	}

}

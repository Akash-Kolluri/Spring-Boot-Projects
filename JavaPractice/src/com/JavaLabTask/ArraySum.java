package com.JavaLabTask;

import java.util.Scanner;

public class ArraySum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the array size ");
		int n=sc.nextInt();
		int a[]=new int[n];
		int s=0;
		System.out.println("Enter the array elements ");
		for(int i=0;i<n;i++) {
			a[i]=sc.nextInt();
			s+=a[i];
		}
  System.out.println("The Array Sum is : "+ s);
	}

}

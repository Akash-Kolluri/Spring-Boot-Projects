package com.JavaLabTask;

import java.util.Arrays;
import java.util.Scanner;

public class ArrayReverse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the array size ");
		int n=sc.nextInt();
		int arr[]=new int[n];
		
		System.out.println("Enter the array elements ");
		for(int i=0;i<n;i++) {
			arr[i]=sc.nextInt();
			
		}
		
		int b[]=new int[n];
		int cnt=0;
		System.out.println("hi");
		for(int a:arr) {
			int na=0;
			int r=0;
			while(a>0) {
				r=a%10;
				na=na*10+r;
				a=a/10;
			}
			b[cnt]=na;
			cnt+=1;
		}
		System.out.println("The Array Reversal is : "+Arrays.toString(b));
	}

}

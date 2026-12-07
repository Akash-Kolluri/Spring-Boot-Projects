package com.JavaLabTask;

import java.util.Scanner;

public class CountTwo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the array size");
		int n=sc.nextInt();
		int arr[]=new int[n];
		System.out.println("enter the array elements");
		for(int i=0;i<n;i++) {
			arr[i]=sc.nextInt();
		}
		int cnt=0;
		
		for(int a:arr) {
			int r=0;
			while(a>0) {
				r=a%10;
				a/=10;
				if(r==2) {
					cnt+=1;
				}
				
				
			}
		}
		System.out.println("The Count of 2 is : "+cnt);

	}

}

package com.JavaLabTask;

import java.util.Scanner;

public class CountEvenOdd {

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
		int Oddcnt=0;
		int Evencnt=0;
		for(int a:arr) {
			if(a%2==0) {
				Evencnt+=1;
			}
			else {
				Oddcnt+=1;
			}
		}
		System.out.println("The even numbers cnt is : "+Evencnt);
		System.out.println("The odd numbers cnt is : "+Oddcnt);
	}

}

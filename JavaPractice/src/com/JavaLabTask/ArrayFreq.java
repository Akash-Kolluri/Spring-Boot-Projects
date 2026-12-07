package com.JavaLabTask;

import java.util.Scanner;

public class ArrayFreq {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a number");
		int n=sc.nextInt();
		int arr[]=new int[n];
		for(int i=0;i<n;i++) {
			arr[i]=sc.nextInt();
		}
		for(int i=0;i<n;i++) {
			int cnt=0;
			boolean stat=false;
			for(int j=0;j<i;j++) {
				if(arr[i]==arr[j]) {
					stat=true;
					break;
				}
			}
			if(!stat) {
			for(int k=0;k<n;k++) {
				if(arr[i]==arr[k]) {
					cnt+=1;
				}
			}
			System.out.println(arr[i]+" -> "+cnt);
		}
		}

	}

}

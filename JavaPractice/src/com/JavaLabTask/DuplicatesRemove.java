package com.JavaLabTask;

import java.util.Scanner;

public class DuplicatesRemove {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a number ");
		int n=sc.nextInt();
		System.out.println("enter arr elements");
		int a[]=new int[n];
		for(int i=0;i<n;i++) {
			a[i]=sc.nextInt();
		}
		for(int i=0;i<n;i++) {
			boolean stat=false;
			for(int j=0;j<i;j++) {
				if(a[i]==a[j] & i!=j) {
					stat=true;
					break;
				}
			}
			if(!stat) {
				System.out.print(a[i]+" ");
			}
			
		}

	}

}

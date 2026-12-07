package com.JavaLabTask;

import java.util.Arrays;
import java.util.Scanner;

public class MergeArrays {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter 1st array size");
		int n=sc.nextInt();
		System.out.println("enter 2nd array size");
		int m=sc.nextInt();
		int [] arr1=new int[n];
		int [] arr2=new int[m];
		int [] res=new int[n+m];
		System.out.println("enter 1st arrays elements");
		for(int i=0;i<n;i++) {
			arr1[i]=sc.nextInt();
		}
		System.out.println("enter 2nd arrays elements");
		for(int i=0;i<m;i++) {
			arr2[i]=sc.nextInt();
		}
		for(int i=0;i<n;i++) {
			res[i]=arr1[i];
		}
		for(int i=0;i<m;i++) {
			res[n+i]=arr2[i];
		}
		System.out.println("Merged arrays is : "+Arrays.toString(res));


	}

}

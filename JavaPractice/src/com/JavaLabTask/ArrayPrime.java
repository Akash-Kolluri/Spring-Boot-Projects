package com.JavaLabTask;

import java.util.Arrays;
import java.util.Scanner;

public class ArrayPrime {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       Scanner sc=new Scanner(System.in);
       System.out.println("enter the size of the arr :");
       int n=sc.nextInt();
       int [] arr=new int[n];
       for(int i=0;i<n;i++) {
    	   arr[i]=sc.nextInt();
       }
       System.out.println("The given array is : "+Arrays.toString(arr));
       System.out.println("the Prime Numbers in array are :");
       for(int a:arr) {
    	   int cnt=0;
    	   for (int i=2;i<a/2;i++) {
    		   if(a%i==0) {
    			   cnt+=1;
    		   }
    	   }
    	   if(cnt==0) {
    		   System.out.print(a+" ");
    	   }
       }
	}

}

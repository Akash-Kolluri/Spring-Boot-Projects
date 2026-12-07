package com.JavaLabTask;

import java.util.Scanner;

public class ArrayPrimeRange {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
      Scanner sc=new Scanner(System.in);
      System.out.println("Enter the start range :");
      int st=sc.nextInt();
      System.out.println("enter the last range :");
      int lt=sc.nextInt();
      System.out.println("The prime numbers in the range are : ");
      for(int i=st;i<=lt;i++) {
    	  int cnt=0;
    	  for(int j=1;j<=i;j++) {
    		  if (i%j==0) {
    			  cnt++;
    		  }
    	  }
    	  if (cnt==2) {
    		  System.out.print(i+" ");
    	  }
      }
	}

}

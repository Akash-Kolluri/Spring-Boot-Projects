package com.JavaLabTask;

import java.util.Scanner;

public class AutoMorphic {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a number : ");
		int n=sc.nextInt();
        int sqrN=n*n;
        int r=0;
        int r1=0;
        boolean stat=false;
        while (n>0) {
        	r=sqrN%10;
        	r1=n%10;
        	if(r==r1) {
        		stat=true;
        		
        	}
        	else {
        		stat=false;
        		break;
        	}
        	n=n/10;
        	sqrN=sqrN/10;
        }
        if(stat)
        System.out.println("Given number is AutoMorphic Number");
        else {
     System.out.println("Not a AutoMorphic NUmber");
        }

	}

}

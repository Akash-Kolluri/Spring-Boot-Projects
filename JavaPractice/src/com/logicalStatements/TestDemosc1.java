package com.logicalStatements;
import java.util.Scanner;
public class TestDemosc1 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a number");
		int a =sc.nextInt();
		System.out.println("enter b number");
		int b =sc.nextInt();
		System.out.println("enter your choice");
		String choice=sc.next();
		int res=0;
		switch(choice) {
		case "add"->{
			System.out.println("addition operation");
			res=a+b;
		}
		case "sub"->{
			System.out.println("substraction operation");
			res=a-b;
		}
		case "mul"->{
			System.out.println("multiplication operation");
			res=a*b;
		}
		case "div"->{
			System.out.println("division operation");
			res=a/b;
		}
		case "mod"->{
			System.out.println("modulus operation");
			res=a%b;
		}
		default ->{
			System.out.println("invalid choice");
		}
		}
		
		System.out.println("the result is "+res);
        System.out.println("thqs for using this calc, have a nice day!!!");		
 
	}

}

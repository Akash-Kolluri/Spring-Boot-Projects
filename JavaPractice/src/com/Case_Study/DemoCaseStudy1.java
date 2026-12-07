package com.Case_Study;

import java.util.Scanner;

public class DemoCaseStudy1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		String pwd="Akash@123";
		int cnt=0;
		boolean stat=false;
		do {
			System.out.println("Enter a password");
			String enterpwd=sc.next();
			if (pwd.equals(enterpwd)){
				System.out.println("Login Successful");
				stat=true;
				break;
			}
			else {
				System.out.println("Incorrect Password");
			}
			cnt+=1;
		}while(cnt<3);
		
 if(!stat) {
	 System.out.println("Account Locked");
 }
	}

}

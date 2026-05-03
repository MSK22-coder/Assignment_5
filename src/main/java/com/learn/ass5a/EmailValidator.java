package com.learn.ass5a;

import java.util.Scanner;

public class EmailValidator {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter company name:");
		String st=sc.nextLine();
		
		System.out.println("Enter email id: ");
		
		String str=sc.nextLine();
		
		if(isValid(str,st)) {
			System.out.println("Valid Email");
		}
		else {
			System.out.println("Invalid Email ID");
		}
		
	}

	private static boolean isValid(String str,String st) {
		if(str.contains("@") && str.endsWith(st+".com")) {
		return true;
		}
		else {
		
		return false;}
	}
			

}

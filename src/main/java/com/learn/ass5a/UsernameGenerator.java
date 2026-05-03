package com.learn.ass5a;

import java.util.Scanner;

public class UsernameGenerator {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter full name:");
		
		String str=sc.nextLine();
		str=str.strip();
		
		int n=str.lastIndexOf(" ");
		String str1=str.substring(0,n).replace(" ","");
		String  str2=str.substring(n+1);
		
		String string=str1.toLowerCase()+'.'+str2.toLowerCase();
		
		System.out.println(string);
	}

}

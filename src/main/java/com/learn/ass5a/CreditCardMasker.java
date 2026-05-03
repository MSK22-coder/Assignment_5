package com.learn.ass5a;

import java.util.Scanner;

public class CreditCardMasker {

	public static void main(String[] args) {
		
		Scanner sc =new Scanner(System.in);
		
		System.out.println("Enter credit card number seperated by -");
		
		String str=sc.nextLine();
		String str1="";
		
		int n=str.lastIndexOf("-");
		
		//System.out.println(n);
		
		for(int i=0;i<n;i++) {
			char ch=str.charAt(i);
			if(Character.isDigit(ch)) {
				str1+='*';
				
			}
			if(ch=='-') {
				str1+='-';
			}
		}
		str1+=str.substring(n);
		
		System.out.println(str1);

	}

}

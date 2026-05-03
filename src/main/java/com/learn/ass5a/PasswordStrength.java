package com.learn.ass5a;

import java.util.Scanner;

public class PasswordStrength {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
	
		System.out.println("Enter password");
		
		String str=sc.nextLine();
		
		if(str.length()<8) {
			System.out.println("Must be minimun 8 letters");
			return;
		}
		boolean hasUpper=false,hasDigit=false,hasLower=false,hasSpecial=false;
		for(int i=0;i<str.length();i++) {
		hasUpper |= Character.isUpperCase(str.charAt(i));
		hasDigit |=Character.isDigit(str.charAt(i));
		hasLower |=Character.isLowerCase(str.charAt(i));
		hasSpecial |=(!Character.isLetterOrDigit(str.charAt(i))&&!Character.isWhitespace(str.charAt(i)));
		 
		}
		if(hasUpper && hasLower && hasDigit && hasSpecial) {
			System.out.println("Strong");
		}
		else {
			System.out.println("weak");
		}
		
	}

}

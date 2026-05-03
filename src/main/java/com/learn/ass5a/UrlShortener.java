package com.learn.ass5a;

import java.util.Scanner;

public class UrlShortener {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter url:");
		
		String str=sc.nextLine();
		
		str=str.toLowerCase().replaceAll(" ", "-");
		StringBuffer st=new StringBuffer(str);
		for(int i=st.length()-1;i>=0;i--) {
			char ch=st.charAt(i);
			if(!Character.isLetterOrDigit(ch)&&!Character.isWhitespace(ch)&& ch !='-') {
				st.deleteCharAt(i);
			}
		}
		
		System.out.println(st);
	}

}

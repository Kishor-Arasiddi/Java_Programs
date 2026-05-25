package interview_programs;

import java.util.Scanner;

public class reverseString {

	public static void main(String[] args) {
//	   Scanner sc=new Scanner(System.in);
//	   System.out.println("Enter a String:");
//	   String str = sc.next();
//	   StringBuffer rev;
//	   StringBuffer sb=new StringBuffer(String.valueOf(str));
//	   rev = sb.reverse();
//	   System.out.println("Reversed String ="+rev);
	   
	   reverseString();
	}
	
	public static void reverseString() {
		String s="HELLO";
		String rev="";
		
		for(int i=s.length()-1; i>=0;i--) {
			rev += s.charAt(i);
		}
		System.out.println("Reversed String= "+rev);
	}
}

package demo;

import java.util.Scanner;

public class Reverse {

	public static void main(String[] args) {
		
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter a string:");
	String str = sc.next();
	StringBuffer rev;
	StringBuffer sb=new StringBuffer(String.valueOf(str));
	rev=sb.reverse();
	System.out.println("Reverse string is:"+rev);
	System.out.println("-------------");
	reverse();
	}
	
	public static void reverse() {
		Scanner sc1=new Scanner(System.in);
		System.out.println("Enter a number:");
		int num = sc1.nextInt();
		StringBuffer rev;
		StringBuffer sb1=new StringBuffer(String.valueOf(num));
		rev=sb1.reverse();
		System.out.println("Reverse number is:"+rev);
	}
	
}

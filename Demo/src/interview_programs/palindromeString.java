package interview_programs;

import java.util.Scanner;

public class palindromeString {

	public static void main(String[] args) {
		
/*		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a String:");
		String str = sc.next();
		String Org_str = str;
		StringBuffer rev;
		StringBuffer sb=new StringBuffer(String.valueOf(str));
		rev=sb.reverse();
		
		if(Org_str.contentEquals(rev)) {
			System.out.println(Org_str+" is a palindrome string");
		}
		else {
			System.out.println(Org_str+" is not a palindrome string");
		}
*/
		
		String s="lol";
		String rev="";
		String org=s;
		
		for(int i=s.length()-1; i>=0;i--) {
			rev += s.charAt(i);
		}
		
		if(org.equals(rev)) {
			System.out.println(org+" is palindrome String");
		}
		else {
			System.out.println(org+" is not palindrome string");
		}
		
	}
}

package interview_programs;

import java.util.Scanner;

//Program to count words in a string
public class CountTheWords {

	public static void main(String[] args) {
		
		System.out.println("Enter a string:");
		Scanner sc=new Scanner(System.in);
		String s=sc.nextLine();
		
		int count=1;
		for(int i=0;i<s.length()-1;i++) {
			if(s.charAt(i)==' ' && s.charAt(i+1)!=' ') {
				count++;
			}
		}
		
		System.out.println("Number of words in string: "+count);

	}
}

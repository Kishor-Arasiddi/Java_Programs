package interview_programs;

import java.util.Scanner;

public class palindromeNumber {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number:");
		int num = sc.nextInt();
		int org_num = num;
		int revnum=0;
		
		while(num != 0) {
			int rem=num%10;
			revnum=revnum*10+rem;
			num=num/10;
		}

		if(org_num==revnum) {
			System.out.println(org_num+" is a palindrome number");
		}
		else {
			System.out.println(org_num+" is not a palindrome number");
		}
	}
}

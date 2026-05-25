package interview_programs;

import java.util.Scanner;

public class SecondLargestNumber {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter a number1:");
		int a = sc.nextInt();
		
		System.out.println("Enter a number2:");
		int b = sc.nextInt();
		
		System.out.println("Enter a number3:");
		int c = sc.nextInt();
		
		if(a>b && a>c) {
			if(b>c) {
			   System.out.println(b+"is second largest number");
			}
			else {
			System.out.println(c+"is second largest number");
			}
		}
		else if(b>a && b>c) {
			if(a>c) {
				System.out.println(a+"is second largest number");
			}
			else {
				System.out.println(c+"is second largest number");
			}
		}
		else {
			if(a>b)
			  System.out.println(a+"is second largest number ");
			else
			  System.out.println(b+"is second largest number");
		}
	}
}

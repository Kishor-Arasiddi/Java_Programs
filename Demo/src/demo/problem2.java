package demo;

import java.util.Scanner;

public class problem2 {

	//write a program to print multiplication table of a given number using for loop
	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number: ");
		int num = sc.nextInt();
		
		int i=1;
		while(i<11) {
			System.out.println(num+" X "+i+" = "+num*i);
			i+=1;
		}
	}
	
}

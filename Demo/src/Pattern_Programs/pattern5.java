/*
     *
     * *
     * * *
     * * * *
     * * * * *
 */ 
package Pattern_Programs;

import java.util.Scanner;

public class pattern5 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);             
		System.out.println("Enter a number: ");
		int num = sc.nextInt();
		
		for(int i=0;i<num;i++) {
			for(int j=0;j<=i;j++) {
				System.out.print("* ");
			}
			System.out.println();
		}
		pattern1();
		pattern2();
		pattern3();
		pattern4();
	}
	
	public static void pattern1() {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number: ");
		int num = sc.nextInt();
		int number=1;
		
		for(int i=0;i<num;i++) {
			for(int j=0;j<=i;j++) {
				System.out.print(number+" ");
				number++;
			}
			System.out.println();
		}
		}
	
	public static void pattern2() {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number: ");
		int num = sc.nextInt();
		
		for(int i=0;i<num;i++) {
			int number=1;
			for(int j=0;j<=i;j++) {
				System.out.print(number+" ");
				number+=1;
			}
			System.out.println();
		}
	}
	
	public static void pattern3() {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number: ");
		int num = sc.nextInt();
		
		for(int i=0;i<num;i++) {
			char a='A';
			for(int j=0;j<=i;j++) {
				System.out.print(a+" ");
				a+=1;
			}
			System.out.println();
		}
	}
	
	public static void pattern4() {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number: ");
		int num = sc.nextInt();
		
		char a='a';
		for(int i=0;i<num;i++) {
			for(int j=0;j<=i;j++) {
				System.out.print(a+" ");
				a+=1;
			}
			System.out.println();
		}
	}
	}


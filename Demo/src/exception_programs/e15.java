package exception_programs;

import java.util.Scanner;

public class e15 {

	static final int actualpin=2002;
	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the pin");
		int enteredpin=sc.nextInt();
		
		if (enteredpin==actualpin) {
			System.out.println("Transaction continues");
		}
		else {
			System.out.println("Transaction declined");
			throw new ArithmeticException();
		}
	}
}

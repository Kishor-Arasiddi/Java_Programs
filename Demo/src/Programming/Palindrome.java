package Programming;

import java.util.Scanner;

public class Palindrome {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number: ");
		int num = sc.nextInt();
		sc.close();
		
		int org_num=num;
		int reversedNum=0;
		
		
	    // Reversing the number
		while(num!=0) {
			int remainder=num % 10;
			reversedNum=reversedNum*10+remainder;
			num=num/10;
		}
		
		if(org_num==reversedNum) {
			System.out.println(org_num+" is palindrme number");
		}
		else {
			System.out.println(org_num+" is not palindrome number");
		}
		
	}
}

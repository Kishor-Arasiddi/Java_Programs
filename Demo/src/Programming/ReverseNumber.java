package Programming;

import java.util.Scanner;

public class ReverseNumber {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number: ");
		int num = sc.nextInt();
		sc.close();
		
		int reversedNum=0;
		
		
		while(num!=0) {
			int remainder=num%10;
			reversedNum=reversedNum*10+remainder;
			num=num/10;
		}
		System.out.println("Reversed number is "+reversedNum);
		
	}
}

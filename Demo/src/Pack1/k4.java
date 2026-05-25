package Pack1;

import java.util.Scanner;

public class k4 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number : ");
		int num=sc.nextInt();
		System.out.print(findFactorial(num));
	}
	public static int findFactorial(int num) {
		int fact=1;
		for (int i = 1; i <=num; i++) {
			fact=fact*2;
		}
		return fact;
	}
}

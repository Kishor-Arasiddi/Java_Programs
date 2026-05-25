package interview_programs;

//import java.util.Scanner;

public class PrimeNumber {
	
	public static void main(String[] args) {
		
//		Scanner sc=new Scanner(System.in);
//		System.out.println("Enter a number:");
//		int num = sc.nextInt();
//		int count=0;
//		
//		if(num>1) {
//			for(int i=1;i<=num;i++) {
//				if(num%i == 0) {
//					count++;
//				}
//			}
//			if(count==2) {
//				System.out.println("Prime number");
//			}
//			else {
//				System.out.println("Not a prime number");
//			}
//		}
//		else {
//			System.out.println("Not a prime number");
//		}
		
		//-----------------or----------------------- 
		
		System.out.println(prime(7));
	}
		
		public static String prime(int n) {
			for(int i=2;i<n;i++) {
				if(n%i==0) {
					return "Not prime number";
				}
			}
			return "Prime number";
	}
	

}

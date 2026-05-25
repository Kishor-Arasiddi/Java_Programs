  /*
    * * * * *
    * * * * *
    * * * * *
    * * * * *
    * * * * *
  */

package Pattern_Programs;

import java.util.Scanner;

public class pattern1 {                               
                                                      
	public static void main(String[] args) {          
//		int row=5,column=5; 
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a Number: ");
		int num = sc.nextInt();
		
		for(int i=0;i<num;i++) {
			for(int j=0;j<num;j++) {
				System.out.print(" *");
			}
			System.out.println("");
	
		}
		
	}
}

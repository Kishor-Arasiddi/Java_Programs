package demo;

import java.util.Scanner;

//Take a matrix as input from the user. Search for a given number x and point the indices at which it occurs.
public class p2 {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		int rows = sc.nextInt();
		int cols = sc.nextInt();
		
		int[][] numbers=new int[rows][cols];
		
		//input
		for(int i=0;i<rows;i++) {
			for(int j=0;j<cols;j++) {
				numbers[i][j]=sc.nextInt();
			}
		}
		System.out.println("----------------");
    
	/*   //output
		for(int i=0;i<rows;i++) {
			for(int j=0;j<cols;j++) {
				System.out.print(numbers[i][j] + " ");
			}
			System.out.println();
		} */
		
		
		/*for(int j=0;j<cols;j++) {
			for(int i=0;i<rows;i++) {
				System.out.print(numbers[i][j] + " ");
			}
			System.out.println();
		} */
	
		int x=sc.nextInt();
		
		for(int i=0;i<rows;i++) {
			for(int j=0;j<cols;j++) {
				if(numbers[i][j]==x) {
					System.out.println("x found at locations ("+ i +","+j+")");
				}
			}
		}
	}
		
}

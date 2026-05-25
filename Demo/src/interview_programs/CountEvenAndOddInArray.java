package interview_programs;

import java.util.ArrayList;
import java.util.List;

public class CountEvenAndOddInArray {

	public static void main(String[] args) {
		
		int a[]= {2,4,5,6,2,9};
		
	   List<Integer> even =new ArrayList<Integer>();
	   List<Integer> odd =new ArrayList<Integer>();
	   
	   for(int i=0;i<a.length;i++) {
		   if(a[i]%2==0) {
			   even.add(a[i]);
		   }
		   else {
			   odd.add(a[i]);
		   }
	   }
	   System.out.println(even+" "+odd);
	   
	}
}

package array_programs;

import java.util.Arrays; //import will automatically added when we use in built features of java. Here we use (Arrays.toString(a));
                                  

public class a6{
  
	public static void main(String[] args) {
		int[] a= {10,20,30,40,50};
		System.out.println(Arrays.toString(a));
        for(int i=0;i<a.length/2;i++) {              //Now here a.length/2=5/2= 2
        	a[i]=a[i]+a[a.length-1-i];
        	a[a.length-1-i]=a[i]-a[a.length-1-i];
        	a[i]=a[i]-a[a.length-1-i];
        }
        System.out.println(Arrays.toString(a));
	}
}

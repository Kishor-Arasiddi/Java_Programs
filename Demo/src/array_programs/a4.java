package array_programs;

public class a4 {

	public static void main(String[] args) {
		int[] a= {10,20,30,40,50};
		
		int product=1;
		for(int i=1;i<a.length;i++) {
			product*=a[i];      //(or) product=product*a[i]
		}
		System.out.println(product);
	}
}

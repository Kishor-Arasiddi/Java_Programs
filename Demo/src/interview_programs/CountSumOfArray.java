package interview_programs;

public class CountSumOfArray {

	public static void main(String[] args) {
		
		int a[]= {2,5,6,7,9};
		int sum=0;
		
//		for(int lv:a) {
//			sum=sum+lv;
//		}
		
		for(int i=0;i<=a.length-1;i++) {
			sum=sum+a[i];
		}
		System.out.println(sum);
	}
}

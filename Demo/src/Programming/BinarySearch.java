package Programming;

public class BinarySearch {

	public static void main(String[] args) {
		int[] a= {17,22,43,62,89};
		binarysearch(a,22);
	}
		
		public static void binarysearch(int[] a,int key) {
          int start=0;
          int end=a.length-1;
          boolean flag=true;
          while (start<=end) {
			int mid=(start+end)/2;
			if (a[mid]==key) {
				System.out.println("Element found at :"+mid+" index");
				flag=true;
				break;
			} else if(key>a[mid]) {
               start=mid+1;
			} else if(key<a[mid]) {
				end=mid-1;
			}
			
			if (flag==false) {
				System.out.println("Element is not found in array");
				
			}
			
		}
	}
	
}

	

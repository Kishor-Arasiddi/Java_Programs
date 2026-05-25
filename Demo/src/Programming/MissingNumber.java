package Programming;

public class MissingNumber {

	public static void main(String[] args) {
	int arr[] = {10,20,40,50};
	int currentsum=0,actualsum=0;
	
	for(int i=0;i<arr.length;i++) {
		currentsum += arr[i];
	}
	
	for(int i=10;i<=10;i+=10){
		actualsum +=i;
	}
	
	int missingnumber = currentsum-actualsum;
	
	System.out.println("The missing number is:"+missingnumber);
	
	}
}

	 
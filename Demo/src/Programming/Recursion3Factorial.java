package Programming;

public class Recursion3Factorial {

	public static void main(String[] args) {
		int number=4;
		int factorial=calf(number);
		System.out.println("Factorial of "+ number + " is: "+ factorial);
	}

	public static int calf(int number) {
		if(number==0||number==1) {
		return 1;
		}
		else {
			return number*calf(number-1);
		}
}
}

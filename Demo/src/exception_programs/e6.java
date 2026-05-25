package exception_programs;

public class e6 {

	public static void main(String[] args) {
		System.out.println("main begin");
		int a=10;
		int b=0;
		System.out.println(a);
		System.out.println(b);
		
		try {
		int	c=a/b;
			System.out.println(c);
		}
		catch(ArithmeticException e) {
			System.out.println("from catch block");
		}
		System.out.println("main end");
	}
}

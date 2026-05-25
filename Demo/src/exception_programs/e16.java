package exception_programs;

public class e16 {
	
	public static void main(String[] args) {
		System.out.println("main begin");
		try {
			int a=10/0;
		} 
		finally {
			System.out.println("from finally block");
		}
		System.out.println("main end");
	}

}

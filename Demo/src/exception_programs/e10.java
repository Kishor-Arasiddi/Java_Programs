package exception_programs;

public class e10 {
	
	public static void main(String[] args) {
		System.out.println("main begin");
		try {
			test1();
		}
		catch(ArithmeticException e) {
			System.out.println("from catch block");
		}
		System.out.println("main end");
	}
			
		  public static void test1() {
			  System.out.println("test1 begin");
			  test2();
			  System.out.println("test1 end");
		  }
		  public static void test2() {
			  System.out.println("test2 begin");
			  int a=10/0;
			  System.out.println(a);
			  System.out.println("test2 end");
		  }
}

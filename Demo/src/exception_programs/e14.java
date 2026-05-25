package exception_programs;

public class e14 {

	public static void main(String[] args) {
		System.out.println("main begin");
			test1();
		System.out.println("main end");
	}
	public static void test1() {
		System.out.println("test1 begin");
		try {
		test2();
		}
		catch(ClassNotFoundException e) {
			System.out.println("from catch block");
		}
		System.out.println("test1 end");
	}
	public static void test2() throws ClassNotFoundException{
		System.out.println("test2 begin");
		Class.forName("Raina");
		System.out.println("test2 end");
		
	}
}

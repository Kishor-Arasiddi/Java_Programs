package exception_programs;

public class e13 {

	
	public static void main(String[] args) throws ClassNotFoundException,InterruptedException {
		System.out.println("from main of e13");
		Class.forName("e12");
		Thread.sleep(300);
	}
}

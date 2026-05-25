package exception_programs;

public class e12 {

	static {
		System.out.println("from static block of e12");
	}
	
	public static void main(String[] args) {
		System.out.println("from main of e12");
		
		try {
			Class.forName("exception_programs.e11");
		}
		catch(ClassNotFoundException e) {
			System.out.println("from catch block");
		}
	}
}

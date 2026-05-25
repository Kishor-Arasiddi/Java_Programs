package exception_programs;

public class e7 {

	public static void main(String[] args) {
		String s="Abc123";
		
		try {
		int num	= Integer.parseInt(s);
		System.out.println(num);
		}
		catch(NumberFormatException ob) {
			System.out.println("from catch block");
		}
	}
}

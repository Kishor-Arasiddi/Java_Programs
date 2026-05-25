package exception_programs;                   
                                         
public class e8 {

	 public static void main(String[] args) {              //A single try block can have multiple catch block, 
		try {                                               //but we can't have multiple try block for single catch block.
			int a = 10/0;
			System.out.println(a);
		}
		catch (ArrayIndexOutOfBoundsException e) {
			System.out.println("From catch block-1");
		}
		catch (NumberFormatException e) {
			System.out.println("From catch block-2");
		}
		catch (ArithmeticException e) {
			System.out.println("From catch block-3");
		}
	}                               
}

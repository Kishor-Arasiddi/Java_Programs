package exception_programs;
                                                      //When there are multiple catch blocks the order of the catch block should                                                   //be from child class to parent class type.
public class e9 {                                      //be from child class to parent class type.

	public static void main(String[] args) {
		     try { 
		    	 int a=10/0;
		    	 System.out.println(a);
		    }
		     catch(ArrayIndexOutOfBoundsException e) {
		    	 System.out.println("from catch block-1");
		     }
		     catch(ArithmeticException e) {
		    	 System.out.println("from catch block-2");
		     }
       }
    }
 

package wrapper_programs;                 //Boxing=>converting primitive data to wrapper class object.

public class W1 {

	public static void main(String[] args) {
		int num1= 100;
		Integer obj=Integer.valueOf(num1);
		System.out.println(num1);
		System.out.println(obj);
		
		boolean num2=true;
		Boolean obj2=Boolean.valueOf(num2);
		System.out.println(num2);
		System.out.println(obj2);
	}
}

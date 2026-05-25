package wrapper_programs;

public class W10 {

	public static void main(String[] args) {
		String s1="200";
		String s2="true";
		String s3="278.543";
		String s4="$";
		
		int num1=Integer.parseInt(s1);
		boolean num2=Boolean.parseBoolean(s2);
		double num3=Double.parseDouble(s3);
		
		
		System.out.println(num1);
		System.out.println(num2);
		System.out.println(num3);
	}
}

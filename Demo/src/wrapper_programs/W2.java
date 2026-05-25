package wrapper_programs;                              //Unboxing=>converting wrapper class object to primitive data.

public class W2 {

	public static void main(String[] args) {
		Long obj = new Long(10000000);
		long num1=obj.longValue();
		System.out.println(obj);
		System.out.println(num1);
		System.out.println("----------");
		
		Double obj2=new Double(245.678);
		double num2=obj2.doubleValue();
		System.out.println(obj2);
		System.out.println(num2);
	}
}

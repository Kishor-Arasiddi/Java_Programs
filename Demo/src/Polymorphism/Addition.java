package Polymorphism;

public class Addition {

	public static void add(int a,int b) {
		int sum=a+b;
		System.out.println("From add-1,sum="+sum);
	}
	
	public static void add(float a,double b) {
		double sum=a+b;
		System.out.println("From add-2,sum="+sum);
	}
	
	public static void add(String a,char b) {
		String sum=a+b;
		System.out.println("From add-3,sum="+sum);
	}
	
	public static void main(String[] args) {
		add(500,1000);
		add(47.54f,567.432d);
		add("JAVA",'@');
	}


	
}

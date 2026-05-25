package Abstraction_Programs;

public class p1 implements I1 {

	public void test1() {
		System.out.println("From test1 of p1");
	}
	
	public void test2() {
		System.out.println("From test2 of p1");
	}
	
	public static void main(String[] args) {
		p1 ob=new p1();
		ob.test1();
		ob.test2();
		
	}
	
}

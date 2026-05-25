package Abstraction_Programs;                                             //connects j1&i2.

public class j2 extends j1 implements i2 {

	public void test2() {
		System.out.println("From test2 of j2");
	}
	
	public static void main(String[] args) {
		i2 ob=new j2();
		ob.test1();
		ob.test2();
	}
}

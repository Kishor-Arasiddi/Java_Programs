package Abstraction_Programs;
                                                    //connects with interface 1&2&3.

public class K1 implements interface3 {
      
	public void test1() {
		System.out.println("From test1 of K1");
	}
	
	public void test2() {
		System.out.println("From test2 of K1");
	}
	
	public void test3() {
		System.out.println("From test3 of K1");
	}
	
	public static void main(String[] args) {
		K1 ob1=new K1();
		ob1.test1();
		ob1.test2();
		ob1.test3();
		System.out.println("-------------------");
		K1 ob2=ob1;
		ob2.test2();
	}
}

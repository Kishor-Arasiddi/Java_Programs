package Abstraction_Programs;

public class m2 {
  
	public void test1() {
	    System.out.println("From test-1 of m2");
	}
	public void test2(int x) {
	    System.out.println("From test-2 of m2");
	}
	
	public static void main(String[] args) {
		m2 ob1 = new m2();
		ob1.test1();
		ob1.test2(200);
		m2 ob2=ob1;
		ob2.test1();
		ob2.test2(400);
	}
	
}

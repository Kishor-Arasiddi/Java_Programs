package Pack1;

public class k3 {
	public void test() {
	 System.out.println("from test of k3 ");
		}
  protected static void main(String[] args) {
	  k3 ob1=new k3();
	  ob1.test();
	  k1 ob2=new k1();//upcasting
	  ob2.test();
}
}

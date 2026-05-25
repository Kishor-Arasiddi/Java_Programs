package Encapsulation_Programs;

public class p2 {
  public static void main(String[] args) {
	  p1 ob=new p1();
	  System.out.println(ob.read());
	  ob.write(200);
	  System.out.println(ob.read());
	  ob.write(700);
	  System.out.println(ob.read());
  }
}

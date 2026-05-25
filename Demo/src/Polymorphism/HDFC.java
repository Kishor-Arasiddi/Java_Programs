package Polymorphism;

public class HDFC extends Bank {
	 public float rateofinterest() {
		   return 6.5f;
	   }
	public static void main(String[] args) {
		Bank b1= new ICICI();
		Bank b2= new Axis();
		Bank b3= new HDFC();
		
		System.out.println(b1.rateofinterest());
		System.out.println(b2.rateofinterest());
		System.out.println(b3.rateofinterest());
	}
}

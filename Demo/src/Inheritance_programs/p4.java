package Inheritance_programs;

public class p4 extends p3{

	int b;
	public p4() {
		super();
		System.out.println("from constructor-1 of p4");
	}
	public p4(int y,int z) {
		super(y);
		System.out.println("from constructor-2 of p4");
		this.b=z;
	}
	public static void main(String[] args) {
		p4 ob=new p4(100,200);
		System.out.println("------------------------");
		System.out.println(ob.a);
		System.out.println(ob.b);
	}
}

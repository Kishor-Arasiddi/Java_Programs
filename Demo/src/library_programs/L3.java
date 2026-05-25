package library_programs;

public class L3 implements Cloneable{

	int a=100;
	int b=200;
	
	public static void main(String[] args) throws CloneNotSupportedException {
		L3 x=new L3();
		L3 ob1=(L3) x.clone();
		L3 ob2=(L3) x.clone();
		L3 ob3=(L3) x.clone();
		
		System.out.println(x.a+","+x.b);
		System.out.println(ob1.a+","+ob1.b);
		System.out.println(ob2.a+","+ob2.b);
		System.out.println(ob3.a+","+ob3.b);
	}
}

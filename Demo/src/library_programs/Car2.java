package library_programs;                            //clone method program.

public class Car2 implements Cloneable {

	String model;
	String color;
	double price;
	
	public Car2(String model,String color,double price) {
		this.model=model;
		this.color=color;
		this.price=price;
	}
	
	public String toString() {
		return "model="+this.model+" color="+this.color+" price="+this.price;
	}
	
	public static void main(String[] args) {
		Car2 c=new Car2("Benz","Black",1000000);
		Car2[] ob= new Car2[4];
		
		for (int i = 0; i < ob.length; i++) {
			try {
				ob[i]=(Car2) c.clone();
			} catch (CloneNotSupportedException e) {
				
			}
		}
		System.out.println(ob[0]);
		System.out.println(ob[1]);
		System.out.println(ob[2]);
		System.out.println(ob[3]);
	}
}

package library_programs;

public class Car1 {

	String model;
	String color;
	double prize;
	
	public String toString() {
		return "Model="+this.model+"  Color="+this.color+"  Price="+this.prize;			
	}
	
	public Car1(String model,String color,double prize) {
		this.model=model;
		this.color=color;
		this.prize=prize;
	}
	public static void main(String[] args) {
		Car1 c1=new Car1("THAR","BLACK",5000000);
		Car1 c2=new Car1("RANGEROVER","RED",7000000);
		Car1 c3=new Car1("FORTUNER","WHITE",9000000);
		
		System.out.println(c1);
		System.out.println(c2);
		System.out.println(c3);
	}
}

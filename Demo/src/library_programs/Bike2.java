package library_programs;

public class Bike2 implements Cloneable {

	int cc,mileage;
	
	
	public Bike2(int cc, int mileage) {
		this.cc=cc;
		this.mileage=mileage;
	}
	
	public String toString() {
		return "cc="+this.cc+" mileage="+this.mileage;
	}
	
	public static void main(String[] args) {
		Bike2 y=new Bike2(200,40);
		Bike2[] ob= new Bike2[4];
		
		for (int i = 0; i < ob.length; i++) {
			try {
				ob[i]= (Bike2) y.clone();
			} catch (CloneNotSupportedException e) {
				
			}
		}
		System.out.println(ob[0]);
		System.out.println(ob[1]);
		System.out.println(ob[2]);
		System.out.println(ob[3]);
	}
}

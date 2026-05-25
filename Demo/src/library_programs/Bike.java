package library_programs;

public class Bike {

	int cc;
	float mileage;
	
	public Bike(int cc,float mileage) {
		this.cc=cc;
		this.mileage=mileage;
	}
	public boolean equals(Object obj) {
		Bike temp=(Bike) obj;
		if (this.cc==temp.cc&&this.mileage==temp.mileage) {
			return true;
		} else {
           return false;
		}
	}
	public static void main(String[] args) {
		Bike pulsar= new Bike(200,35);
		Bike apache= new Bike(200,35);
		
		System.out.println(pulsar.equals(apache));
		System.out.println(apache.equals(pulsar));
	}
}

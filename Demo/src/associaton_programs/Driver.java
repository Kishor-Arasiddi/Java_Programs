package associaton_programs;

public class Driver {

  public static void main(String[] args) {
	
		Engine e=new Engine(2000,7);
		Car c1= new Car("THAR","Black",5000000,e);
		Car c2= new Car("RANGEROVER","Brown",7000000,e);
		Car c3= new Car("FORTUNER","White",8000000,e);
		
		System.out.println(c1.model);
		System.out.println(c1.color);
		System.out.println(c1.price);
		System.out.println(c1.x.cc);
		System.out.println(c1.x.mileage);
		System.out.println("------------------");
		
		System.out.println(c2.model);
		System.out.println(c2.color);
		System.out.println(c2.price);
		System.out.println(c2.x.cc);
		System.out.println(c2.x.mileage);
		System.out.println("------------------");
		
		System.out.println(c3.model);
		System.out.println(c3.color);
		System.out.println(c3.price);
		System.out.println(c3.x.cc);
		System.out.println(c3.x.mileage);
  }


}

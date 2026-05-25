package array_programs;

public class Car {

	String model;
	String color;
	double price;
		
    public Car(String model,String color,double price) {
    	this.model=model;
    	this.color=color;
    	this.price=price;
    }
	
    public  void displaycarinfo() {
		System.out.println("model="+this.model+" color="+this.color+" price="+this.price);
	}
	
	public static void main(String[] args) {
		Car c1=new Car("Benz","black",10000000);
		Car c2=new Car("BMW","brown",8000000);
		Car c3=new Car("Audi","red",7000000);
		
		Car[] ob = {c1,c2,c3};	
		for (int i = 0; i < ob.length; i++) {
		ob[i].displaycarinfo();	
		}
	
	}
}

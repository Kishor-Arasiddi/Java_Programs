package Inheritance_programs;

public class Car extends Vehicle {
   
public Car(String model,String color,double price) {
	super(model,color,price);
}
public static void main(String[] args) {
	Car c1=new Car("Range Rover","White",7000000);
	Car c2=new Car("Thar","Black",5000000);
	System.out.println(c1.model+","+c1.color+","+c1.price);
	System.out.println(c2.model+","+c2.color+","+c2.price);
}
}

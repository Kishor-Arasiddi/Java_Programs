package Inheritance_programs;

public class Tester extends Employee {
	 public Tester(String ename,int eid,double sal) {
		 super(ename,eid,sal);
	 }
	 public void work() {
		  System.out.println("I am a Tester");
		}
}

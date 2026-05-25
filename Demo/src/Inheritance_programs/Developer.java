package Inheritance_programs;

public class Developer extends Employee {
	public Developer(String ename,int eid,double sal) {
      super(ename,eid,sal);
	}
	public void work() {
	  System.out.println("I am a Developer");
	}
   
}

package Polymorphism;

public class Employee {
     String ename;
     int eid;
     double sal;
     
     public Employee(String ename,int eid,double sal) {
    	 this.ename=ename;
    	 this.eid=eid;
    	 this.sal=sal;
     }
     public void displayemployeeinfo(){
    	 System.out.println("ename="+this.ename+" eid="+this.eid+" sal="+this.sal);
     }
     public void work() {
    	 
     }
     
}

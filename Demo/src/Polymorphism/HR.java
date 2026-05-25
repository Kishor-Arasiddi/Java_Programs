package Polymorphism;

public class HR extends Employee{
  public HR(String ename,int eid,double sal) {
	  super(ename,eid,sal);
  }
  public void work() {
	  System.out.println("I am a HR");
  }
  public static void main(String[] args) {
	  Employee e1 = new Developer("yash",111,5000000);
	  Employee e2 = new Tester("Sudeep",222,4000000);
	  Employee e3 = new HR("Darshan",333,3000000);
	  
	  Employee[] ob= {e1,e2,e3};
	  for(int i=0;i<3;i++) {
		  ob[i].displayemployeeinfo();
		  ob[i].work();
		  System.out.println("-------------------------------------");
	  }

  }
}

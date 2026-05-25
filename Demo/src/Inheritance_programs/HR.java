package Inheritance_programs;

public class HR extends Employee {
	 public HR(String ename,int eid,double sal) {
		 super(ename,eid,sal);
	 }
	 public void work() {
		  System.out.println("I am a HR");
		}
	 public static void main(String[] args) {
		 Developer e1=new Developer("Yash",1111,500000);
		 Tester e2=new Tester("Sudheep",2222,450000);
		 HR e3=new HR("Darshan",3333,300000);
		 System.out.println(e1.ename+","+e1.eid+","+e1.sal);
		 e1.work();
		 System.out.println("----------------------------");
		 System.out.println(e2.ename+","+e2.eid+","+e2.sal);
		 e2.work();
		 System.out.println("----------------------------");
		 System.out.println(e3.ename+","+e3.eid+","+e3.sal);
		 e3.work();
		 System.out.println("----------------------------");
	 }
	
}
	 
package library_programs;                           //toString method program.

public class Employee{

	String ename;
	int eid;
	double sal;
	
	public String toString() {
	return "Ename="+this.ename+" Eid="+this.eid+" Sal="+this.sal;
	}
	
	public Employee(String ename,int eid,double sal) {
		this.ename=ename;
		this.eid=eid;
		this.sal=sal;
	}
	public static void main(String[] args) {
		Employee e1= new Employee("Raina",111,100000);
		Employee e2= new Employee("Kohli",222,200000);
		Employee e3= new Employee("Dhoni",333,300000);
		
		System.out.println(e1);
		System.out.println(e2);
		System.out.println(e3);
	}
}

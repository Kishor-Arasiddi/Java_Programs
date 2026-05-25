package library_programs;                     //equals method program.

public class Student {

	String ename;
	int eid;
	String branch;
	
	public Student(String ename,int eid,String branch) {
		this.ename=ename;
		this.eid=eid;
		this.branch=branch;
	}
	public boolean equals(Object obj) {
		Student ob=(Student) obj;
		if (this.ename==ob.ename&&this.eid==ob.eid&&this.branch==ob.branch) {
			return true;
		} else {
           return false;
		}
	}
	public static void main(String[] args) {
		Student s1= new Student("Dhoni",111,"CSE");
		Student s2= new Student("Kohli",222,"ISE");
		
		System.out.println(s1.equals(s2));
	}
}

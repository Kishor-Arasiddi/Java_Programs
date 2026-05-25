package library_programs;

public class Student_hashcode {

	String sname;
	String branch;
	int regno;
	
	public Student_hashcode(String sname,String branch,int regno) {
		this.sname=sname;
		this.branch=branch;
		this.regno=regno;
	}
	public static void main(String[] args) {
		Student_hashcode s1=new Student_hashcode("Dhoni", "CSE", 777777);
		Student_hashcode s2=new Student_hashcode("Kohli", "ISE", 181818);
		Student_hashcode s3=new Student_hashcode("Rohit", "ECE", 454545);
		
		System.out.println(s1.hashCode());
		System.out.println(s2.hashCode());
		System.out.println(s3.hashCode());
	}
}

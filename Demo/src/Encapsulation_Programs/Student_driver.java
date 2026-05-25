package Encapsulation_Programs;

public class Student_driver {

	 public static void main(String[] args) {
    	 Student ob=new Student("Dhoni", 127, "civil",97.76);
    	 System.out.println(ob.get_sname());
    	 System.out.println(ob.get_regno());
    	 System.out.println(ob.get_branch());
    	 System.out.println("----------------");
    	 ob.set_name("Mahendra Singh Dhoni");
    	 System.out.println(ob.get_sname());
    	 System.out.println(ob.get_regno());
    	 System.out.println(ob.get_branch());
     }
}

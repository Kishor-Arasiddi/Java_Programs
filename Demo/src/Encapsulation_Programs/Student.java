package Encapsulation_Programs;

public class Student {
     private String sname;
     private int regno;
     private String branch;
     
     public String get_sname() {
    	return this.sname;
     }
     
     public int get_regno() {
    	return this.regno;
     }
     
     public String get_branch() {
    	 return this.branch;
     }
     
     public void set_name(String x) {
    	 this.sname=x;
     }
     
     public Student(String sname,int regno,String branch,double percentage) {
    	 this.sname=sname;
    	 this.regno=regno;
    	 this.branch=branch; 
     }
     
    
	
}

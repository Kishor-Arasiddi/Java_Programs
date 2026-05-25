package interview_programs;

import java.util.HashSet;

public class DuplicateElementsInArray {

	public static void main(String[] args) {
		
		HashSet<String> h=new HashSet();
		
		String arr[]= {"Java","Python","Selenium","Sql","Java"};
		
		boolean flag=false;
		for(String lv:arr) {
		  if(h.add(lv)==false) {
			  System.out.println("Found duplicate elements="+lv);
			  flag=true;
		  }
		  }
		if(flag==false) {
			System.out.println("Not found duplicate elements");
		}
		
		}
		
	}

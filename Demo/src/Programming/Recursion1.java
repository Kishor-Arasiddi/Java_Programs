package Programming;

public class Recursion1 {
	
   static int i=1;

  public static void main(String[] args) {
	  
   PrintNum();
  }
   
 public static void PrintNum() {
	 if(i<=10) {
		 System.out.println(i);
		 i++;
		 
		 PrintNum();
		 
		
	 }	
  
}
  
}

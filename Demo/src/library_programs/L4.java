package library_programs;                              //finalize method program.

public class L4 {

	int a=100;
	int b=200;
	
	protected void finalize() throws Throwable {
		System.out.println("HE WANTS TO GO TO NETHERLAND");
	}
	
	public static void main(String[] args) throws Throwable {
		L4 ob1= new L4();
		ob1=new L4();
		
		L4 ob2=new L4();
		 ob2=null;
		 
		System.gc();
	}
}

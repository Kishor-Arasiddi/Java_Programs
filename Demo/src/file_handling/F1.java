package file_handling;

import java.io.File;

public class F1 {

	public static void main(String[] args) throws Throwable {
		
		File f = new File("Kishor1");
		f.mkdir();
	
		File f1 = new File("Kishor1","Kishor2");
		f1.mkdir();
		
		File f2=new File(f,"Kishor1.txt");
		f2.createNewFile();
	}
}

package interview_programs;

public class RemoveWhiteSpaces {

	public static void main(String[] args) {
		
		String str="Java   Selenium    Automation    Programming";
		
		System.out.println("Before removing white spaces="+str);
		
		//"\\s" is used to remove spaces
		str=str.replaceAll("\\s", "");
		
		System.out.println("After removing white spaces="+str);
	}
}

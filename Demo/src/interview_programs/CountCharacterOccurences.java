package interview_programs;

//Program to occurences of a character in a string
public class CountCharacterOccurences {

	public static void main(String[] args) {
		
		String s="Java programming is easy";
		int totalcount = s.length();
		int totalccount_afterRemove= s.replace("a", "").length(); //total length after removing 'a'
		int count=totalcount-totalccount_afterRemove;
		System.out.println("Number of occurences of 'a' is: "+count);
	}
}

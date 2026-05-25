package interview_programs;

public class CountVowelsConsonants {

	public static void main(String[] args) {
		
		String s="Hello World";
		int vowels=0,consonants=0;
		s=s.toLowerCase();
		
		for(char c:s.toCharArray()) {
			if(c>='a' && c<='z') {
				if(c=='a' || c=='e' || c=='i' || c=='o' || c=='u') {
					vowels++;
				}else {
					consonants++;
				}
			}
		}
		System.out.println("Vowels= "+vowels);
		System.out.println("Consonants= "+consonants);
	}
}

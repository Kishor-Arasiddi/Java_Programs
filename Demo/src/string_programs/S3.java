package string_programs;

public class S3 {

	public static void main(String[] args) {
		String s= new String("Priyanka");
		System.out.println(s.length());
		System.out.println("---------");
		System.out.println(s.charAt(1));
		System.out.println(s.charAt(5));
		System.out.println("---------");
		char[] ch = s.toCharArray();
		for (int i = 0; i < ch.length; i++) {
			System.out.println(ch[i]);
		}
	}
}

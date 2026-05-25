package string_programs;

public class S6 {

	public static void main(String[] args) {
		String s1 = "  Dee  pika ";
		String s2= s1.trim();
		String s3= s2.replace("ika", "Ranveer");
		System.out.println(s1);
		System.out.println(s2);
		System.out.println(s3);
		System.out.println(s3.indexOf("e"));
		System.out.println(s3.lastIndexOf("e"));
	}
}

package string_programs;

public class S10 {

	public static void main(String[] args) {
		StringBuffer sb = new StringBuffer("Python");
		System.out.println(sb);
		sb.setCharAt(3, '#');
		System.out.println(sb);
		sb.deleteCharAt(5);
		System.out.println(sb);
		sb.reverse();
		System.out.println(sb);
	}
}

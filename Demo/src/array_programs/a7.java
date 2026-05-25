package array_programs;


public class a7 {
	
	int a=100;
	int b=200;

	public static void main(String[] args) {
		a7[] ob=new a7[4];
		ob[0]=new a7();
		ob[1]=new a7();
		ob[2]=new a7();
		ob[3]=new a7();
		
		for (int i = 0; i < ob.length; i++) {
			System.out.println(ob[i].a+","+ob[i].b);
		}
	}
}

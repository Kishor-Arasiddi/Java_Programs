package Programming;                 //towerOfHannoi.

public class Recursion2 {

	public static void main(String[] args) {
		
		int disk=2 ;
		
		towerOfHanoi(disk,"Start","Help","End");
	}
	private static void towerOfHanoi(int disk,String Start,String Help,String End) {
		
		if(disk==1) {
			System.out.println("Transfered "+disk+" from "+Start+" to "+End);
			return;
		}
		
		towerOfHanoi(disk-1,Start,End,Help);
		System.out.println("Transfered "+disk+" from "+Start+" to "+End);
		towerOfHanoi(disk-1,Help,Start,End);
	}
}

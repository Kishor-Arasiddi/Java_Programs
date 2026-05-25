package map_programms;

import java.util.TreeMap;

public class M3 {

	public static void main(String[] args) {
		
	  TreeMap<String,Integer> t = new TreeMap(new StringComparartor());
	  t.put("Sam", 45);
	  t.put("Thamanna", 65);
	  t.put("Kiara", 90);
	   t.put("Disha", 78);
	   
	   System.out.println(t);
	}
}

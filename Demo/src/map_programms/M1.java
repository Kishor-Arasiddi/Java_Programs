package map_programms;

import java.util.HashMap;

public class M1 {

	public static void main(String[] args) {
		HashMap h = new HashMap();
		h.put("Sam", 50);
		h.put(true, 60.55);
		h.put('$', true);
		h.put("disha", 60.55);
		h.put(null, null);
		h.put("Sam", 80);
		System.out.println(h);
	}
}
